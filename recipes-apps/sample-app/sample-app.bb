DESCRIPTION = "Sample application with external dependency"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

# This SRC_URI will be discovered and cloned to bitbake_deps/
SRC_URI = "git://github.com/octocat/Spoon-Knife.git;branch=main;protocol=https"
SRCREV = "bb4cc8d3b2b14f885e0f70dd224bd0da85b5b90b"

S = "${WORKDIR}/git"

inherit allarch

do_install() {
    install -d ${D}${bindir}
    echo "Sample app from meta-test-apps" > ${D}${bindir}/sample-app
    chmod +x ${D}${bindir}/sample-app
}

FILES:${PN} += "${bindir}/sample-app"

