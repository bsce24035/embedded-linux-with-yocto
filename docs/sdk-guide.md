# Generate and Use the Yocto Software Development Kit (SDK)

A Software Development Kit (SDK) provides a standalone cross-compilation toolchain and sysroot.

It allows developers to build applications on a host PC for an embedded target without requiring direct access to the complete Yocto build system.

## 1. Generate the SDK in Yocto

Generate the SDK installer by appending `-c populate_sdk` to the BitBake build command:

```bash
bitbake my-custom-image -c populate_sdk
```

BitBake generates the SDK installer script inside:

```
tmp/deploy/sdk/
```

The generated installer will have a name similar to:

```
poky-glibc-x86_64-my-custom-image-armv7vet2hf-neon-qemuarm-toolchain-4.0.x.sh
```

> **Note:** The exact filename may vary depending on the Yocto version and configured build environment.

## 2. Install the SDK on the Host PC

Navigate to the SDK deployment directory:

```bash
cd tmp/deploy/sdk
```

Make the installer executable:

```bash
chmod +x poky-glibc-x86_64-my-custom-image-*.sh
```

Run the installer:

```bash
./poky-glibc-x86_64-my-custom-image-*.sh
```

During installation:

- Press Enter to accept the default installation path, such as:

  ```
  /opt/poky/4.0.x
  ```

- Enter your sudo password if required to create the installation directory and extract the SDK.

## 3. Activate the SDK Environment

Open a new terminal on the host workstation.

Source the SDK environment setup script:

```bash
source /opt/poky/4.0.*/environment-setup-armv7vet2hf-neon-poky-linux-gnueabi
```

Verify that the `$CC` environment variable points to the ARM cross-compiler:

```bash
echo $CC
```

The output should reference an ARM cross-compilation toolchain.

## 4. Cross-Compile an Application

Create a source file named `hello_sdk.c` on the host machine:

```c
#include <stdio.h>

int main(void)
{
    printf("Hello World from host-compiled Yocto SDK binary!\n");
    return 0;
}
```

Compile the application using the SDK's `$CC` compiler:

```bash
$CC hello_sdk.c -o hello_sdk
```

Verify that the generated binary targets the ARM architecture:

```bash
file hello_sdk
```

Example output:

```
ELF 32-bit LSB executable, ARM, EABI5 ...
```

## 5. Transfer and Execute on the QEMU Target

### Terminal 1: Start QEMU

Launch the virtual target:

```bash
runqemu qemuarm
```

The default QEMU virtual network configuration uses:

```
192.168.7.2
```

### Terminal 2: Transfer the Application

Keep the SDK environment active and transfer the compiled binary using `scp`:

```bash
scp hello_sdk root@192.168.7.2:/root/
```

### Terminal 1: Execute the Application

Inside the QEMU terminal session:

```bash
cd /root
./hello_sdk
```

Expected output:

```
Hello World from host-compiled Yocto SDK binary!
```

## SDK Workflow Summary

The overall workflow is:

```
Yocto Build
    |
    v
Generate SDK
    |
    v
Install SDK on Host
    |
    v
Activate SDK Environment
    |
    v
Cross-Compile Application
    |
    v
Transfer Binary to QEMU
    |
    v
Execute Application on Target
```