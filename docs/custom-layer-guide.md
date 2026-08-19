# Custom Yocto Layer Guide (meta-custom)

This guide explains how to create, configure, and build a modular custom Yocto layer named `meta-custom`.

The layer is used to manage application recipes and custom OS image definitions without modifying core Yocto files.

## 1. Create and Register the Layer

From the `poky/build/` workspace directory, create the custom layer:

```bash
bitbake-layers create-layer ../meta-custom
```

Register the layer with BitBake:

```bash
bitbake-layers add-layer ../meta-custom
```

Verify that the layer has been registered:

```bash
bitbake-layers show-layers
```

## 2. Add a Custom Application Recipe

This section creates a simple `hello` C application as a standalone Yocto recipe.

### 2.1 Create the Recipe Directory

```bash
mkdir -p ../meta-custom/recipes-apps/hello/files
```

### 2.2 Create hello.c

Create:

```
../meta-custom/recipes-apps/hello/files/hello.c
```

Add the following source code:

```c
#include <stdio.h>

int main(void)
{
    printf("Hello World from my custom Yocto layer recipe!\n");
    return 0;
}
```

### 2.3 Create the BitBake Recipe

Create:

```
../meta-custom/recipes-apps/hello/hello_1.0.bb
```

Add:

```bitbake
SUMMARY = "Custom Hello World C application"
DESCRIPTION = "A simple C application built as a standalone recipe in meta-custom layer"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://hello.c"

S = "${WORKDIR}"

do_compile() {
    ${CC} ${CFLAGS} ${LDFLAGS} hello.c -o hello
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 hello ${D}${bindir}
}
```

## 3. Create a Custom Image Recipe

Create the custom image recipe:

```
../meta-custom/recipes-core/images/my-custom-image.bb
```

Add:

```bitbake
SUMMARY = "Custom Embedded Linux OS Image for QEMU ARM"
DESCRIPTION = "Custom image extending core-image-minimal with developmental utilities and custom apps."
LICENSE = "MIT"

require recipes-core/images/core-image-minimal.bb

# Include custom applications and system utilities
IMAGE_INSTALL:append = " \
    openssh \
    python3 \
    python3-pip \
    packagegroup-core-buildessential \
    curl \
    wget \
    git \
    strace \
    hello \
"
```

The custom image extends `core-image-minimal` and adds:

- OpenSSH
- Python 3
- Python pip
- Build-essential tools
- curl
- wget
- Git
- strace
- The custom `hello` application

## 4. Build and Run the Custom Image

Build the custom image:

```bash
bitbake my-custom-image
```

Launch the generated image in QEMU:

```bash
runqemu qemuarm
```

After logging in as `root`, run the custom application:

```bash
hello
```

Verify the installed utilities:

```bash
python3 --version
gcc --version
git --version
```

You should see the corresponding version information for each installed tool.