LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://git@github.com/cu-ecen-aeld/assignments-3-and-later-prudhvi-B007.git;protocol=ssh;branch=master"

PV = "1.0+git${SRCPV}"
#SRCREV = "2a9659a3cfd93590df1ec5a6929cafc79a0dc2ef"
#SRCREV = "${AUTOREV}"
SRCREV = "83f1b209a310e96e6af0155af5b87920130cc67d"


S = "${WORKDIR}/git/server"

FILES:${PN} += "${bindir}/aesdsocket"

inherit update-rc.d
INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "aesdsocket-start-stop"

TARGET_LDFLAGS += "-pthread -lrt"

do_configure() {
    :
}

do_compile () {
    echo "---- DEBUG: Using compiler ----"
    echo "CC=${CC}"
    echo "CFLAGS=${CFLAGS}"
    echo "LDFLAGS=${LDFLAGS}"
    echo "--------------------------------"

    oe_runmake CC="${CC}" \
               CFLAGS="${CFLAGS} --sysroot=${STAGING_DIR_TARGET}" \
               LDFLAGS="${LDFLAGS} --sysroot=${STAGING_DIR_TARGET}"
}



do_install() {
    install -d ${D}${sysconfdir}/init.d
    install -m 0755 ${S}/aesdsocket-start-stop ${D}${sysconfdir}/init.d
    install -d ${D}${bindir}
    install -m 0755 ${S}/aesdsocket ${D}${bindir}
}

