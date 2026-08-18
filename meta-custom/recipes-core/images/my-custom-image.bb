SUMMARY = "Custom Embedded Linux OS Image for QEMU ARM"
DESCRIPTION = "Custom image extending core-image-minimal with developmental utilities and custom apps."
LICENSE = "MIT"

require recipes-core/images/core-image-minimal.bb

# Custom software stack included directly in this image definition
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