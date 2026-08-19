# Yocto QEMU ARM Embedded Linux

A complete Embedded Linux development project built with the **Yocto Project**, targeting the **QEMU ARM (`qemuarm`) machine**.

The project demonstrates a full embedded Linux workflow using Yocto — from build environment setup through a custom metadata layer, custom application and image recipes, SDK generation, ARM cross-compilation, and application deployment/testing inside QEMU.

---

## Overview

This project was developed to gain hands-on experience with the Yocto Project and embedded Linux development. It covers:

- Yocto/Poky build environment setup
- QEMU ARM target configuration
- A custom Yocto metadata layer (`meta-custom`)
- A custom BitBake application recipe
- A custom Linux image recipe
- Package customization
- Yocto SDK generation and installation
- ARM cross-compilation and application deployment
- QEMU-based target testing

The resulting system boots as an ARM embedded Linux environment inside QEMU, with no physical development board required.

---

## Project Architecture

```text
                         Development Host
                                │
                                │
                     ┌──────────▼──────────┐
                     │   Yocto / Poky      │
                     │      BitBake        │
                     └──────────┬──────────┘
                                │
                 ┌──────────────┴──────────────┐
                 │                             │
        ┌────────▼────────┐          ┌─────────▼─────────┐
        │  meta-custom    │          │    Yocto SDK      │
        │                 │          │                   │
        │ Custom Recipe   │          │ Cross Compiler    │
        │ Custom Image    │          │ Sysroot           │
        └────────┬────────┘          └─────────┬─────────┘
                 │                             │
                 │                             │
        ┌────────▼────────┐                    │
        │ Custom Linux    │                    │
        │ Image           │                    │
        └────────┬────────┘                    │
                 │                             │
                 ▼                             ▼
           ┌─────────────┐              ARM Application
           │  QEMU ARM   │◄────────────────────┘
           │  qemuarm    │
           └──────┬──────┘
                  │
                  ▼
          Embedded Linux System
```

---

## Repository Structure

```text
embedded-linux-with-yocto/
│
├── README.md
├── .gitignore
│
├── meta-custom/
│   ├── README.md
│   ├── COPYING.MIT
│   ├── conf/
│   │   └── layer.conf
│   ├── recipes-apps/
│   │   └── hello/
│   │       ├── files/
│   │       │   └── hello.c
│   │       └── hello_1.0.bb
│   └── recipes-core/
│       └── images/
│           └── my-custom-image.bb
│
├── configs/
│   ├── local.conf.sample
│   └── bblayers.conf.sample
│
└── docs/
    ├── qemu-build-guide.md
    ├── custom-layer-guide.md
    └── sdk-guide.md
```

> `build/`, `downloads/`, `sstate-cache/`, temporary build output, and other generated files are intentionally excluded from Git.

---

## Documentation

Detailed, step-by-step instructions live in the [`docs/`](docs) folder. Refer to these guides for the exact commands used to reproduce the project:

| Guide | Description |
|---|---|
| [`docs/qemu-build-guide.md`](docs/qemu-build-guide.md) | Setting up the Yocto/Poky build host and building `core-image-minimal` for QEMU ARM. |
| [`docs/custom-layer-guide.md`](docs/custom-layer-guide.md) | Creating the `meta-custom` layer, the `hello` application recipe, and the `my-custom-image` image recipe. |
| [`docs/sdk-guide.md`](docs/sdk-guide.md) | Generating and installing the Yocto SDK, and cross-compiling/deploying an ARM application. |

---

## Main Components

### Yocto / Poky

The Yocto Project build system constructs the target embedded Linux environment. BitBake processes the metadata provided by the configured layers and produces the target image and SDK.

### Target Machine

```conf
MACHINE = "qemuarm"
```

The target is the QEMU ARM machine, allowing the resulting embedded Linux image to be tested without physical hardware.

### Custom Layer — `meta-custom/`

A dedicated Yocto layer containing the project's custom application recipe and custom image recipe. See [`docs/custom-layer-guide.md`](docs/custom-layer-guide.md) for the full walkthrough.

### Custom Application — `hello`

A simple C application integrated into the build through a standalone BitBake recipe, demonstrating how application source code is added to a Yocto build.

### Custom Image — `my-custom-image`

A project-specific Linux image recipe extending `core-image-minimal`, adding development and diagnostic packages such as `openssh`, `python3`, `git`, and `strace`.

---

## Getting Started

Follow the guides in [`docs/`](docs) in order:

1. **[QEMU Build Guide](docs/qemu-build-guide.md)** — install host dependencies, fetch Poky, and build the base image.
2. **[Custom Layer Guide](docs/custom-layer-guide.md)** — add the `meta-custom` layer and build `my-custom-image`.
3. **[SDK Guide](docs/sdk-guide.md)** — generate the SDK, cross-compile an application, and deploy it to QEMU.

---

## Verify the Target System

Once booted into the QEMU system, useful verification commands include:

```bash
uname -a
uname -m
gcc --version
python3 --version
git --version
top
df -h
ps
```

Available commands depend on the packages included in the custom image.

---

## Build Workflow

```text
1. Obtain Poky
       │
       ▼
2. Configure Yocto build environment
       │
       ▼
3. Add meta-custom
       │
       ▼
4. Configure MACHINE = "qemuarm"
       │
       ▼
5. Build my-custom-image
       │
       ▼
6. Boot image using QEMU
       │
       ▼
7. Verify target Linux system
       │
       ▼
8. Generate Yocto SDK
       │
       ▼
9. Install SDK on development host
       │
       ▼
10. Cross-compile ARM application
       │
       ▼
11. Transfer application to QEMU
       │
       ▼
12. Execute application on target
```

---

## Learning Outcomes

This project provided practical experience with:

- Embedded Linux development
- Yocto Project, Poky, and BitBake
- OpenEmbedded metadata and layer architecture
- BitBake recipes and image recipes
- Cross-compilation and ARM development
- QEMU-based target testing
- Yocto SDK generation and SDK-based application development
- Linux package integration and embedded Linux debugging
- Reproducible build practices
- Git/GitHub project organization