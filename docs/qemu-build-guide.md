# Yocto Project Quick Build for QEMU ARM

## Build Host Requirements

Developing an embedded Linux system is best performed using a native Linux workstation.

The Yocto build process creates all system components from source, including the cross-compilation toolchain and native host tools. Ensure your build host meets the following baseline requirements:

- **Storage:** At least 50 GB of free disk space.
- **Operating System:** A supported Linux distribution such as Ubuntu 22.04 LTS.
- **Software Versions:** Git 1.8.3.1 or greater, tar 1.28 or greater, Python 3.6.0 or greater, GCC 7.5 or greater, and GNU Make 4.0 or greater.

## 1. Install Host Packages

Install the essential Yocto build dependencies on your Ubuntu host workstation:

```bash
sudo apt-get update

sudo apt-get install gawk wget git diffstat unzip texinfo gcc build-essential \
chrpath socat cpio python3 python3-pip python3-pexpect xz-utils debianutils \
iputils-ping python3-git python3-jinja2 libegl1-mesa libsdl2-dev pylint \
xterm python3-subunit mesa-common-dev zstd liblz4-tool
```

## 2. Download Poky Source Code

Clone the official Yocto Poky repository using HTTPS:

```bash
git clone https://git.yoctoproject.org/poky
cd poky
```

Checkout the Kirkstone (4.0) Long-Term Support (LTS) release branch:

```bash
git checkout -t origin/kirkstone -b my-kirkstone
```

## 3. Initialize the Build Environment

From inside the `poky/` directory, execute the environment setup script:

```bash
source oe-init-build-env
```

This script:

- Configures the required terminal environment variables.
- Creates the `build/` workspace directory if it does not already exist.
- Automatically changes the current working directory to `poky/build/`.

## 4. Configure the Target Machine

Edit the local configuration file:

```bash
nano conf/local.conf
```

Set the target machine to QEMU ARM:

```
MACHINE ?= "qemuarm"
```

## 5. Build the OS Image

Build the Yocto base Linux image:

```bash
bitbake core-image-minimal
```

> **Note:** Once the `meta-custom` layer has been integrated, use `bitbake my-custom-image` to build the custom image.

## 6. Simulate the Image in QEMU

Run the generated Linux system using the Yocto QEMU launcher:

```bash
runqemu qemuarm
```

Log in as:

```
root
```

No password is required.