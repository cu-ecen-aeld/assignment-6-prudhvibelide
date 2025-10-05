LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://git@github.com/cu-ecen-aeld/assignments-3-and-later-prudhvi-B007.git;protocol=ssh;branch=master"

PV = "1.0+git${SRCPV}"
#SRCREV = "2a9659a3cfd93590df1ec5a6929cafc79a0dc2ef"
#SRCREV = "${AUTOREV}"
SRCREV = "2a9659a3cfd93590df1ec5a6929cafc79a0dc2ef"


S = "${WORKDIR}/git/server"

FILES:${PN} += "${bindir}/aesdsocket"

inherit update-rc.d
INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "aesdsocket-start-stop"

TARGET_LDFLAGS += "-pthread -lrt"

do_configure() {
    :
}

do_compile() {
    # Explicitly invoke the target compiler instead of relying on CROSS_COMPILE
    ${CC} ${CFLAGS} -o ${S}/aesdsocket ${S}/aesdsocket.c ${LDFLAGS}
}

do_install() {
    install -d ${D}${sysconfdir}/init.d
    install -m 0755 ${S}/aesdsocket-start-stop ${D}${sysconfdir}/init.d
    install -d ${D}${bindir}
    install -m 0755 ${S}/aesdsocket ${D}${bindir}
}

