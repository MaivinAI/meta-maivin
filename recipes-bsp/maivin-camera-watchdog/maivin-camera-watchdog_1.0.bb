SUMMARY = "Restarts the camera and ISP, then reboots, when the camera stops streaming"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = "\
    file://maivin-camera-watchdog \
    file://maivin-camera-watchdog.service \
    file://maivin-camera-watchdog.default \
"

S = "${@d.getVar('UNPACKDIR') or d.getVar('WORKDIR')}"

inherit systemd

RDEPENDS:${PN} = "isp-imx systemd"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${S}/maivin-camera-watchdog ${D}${bindir}/maivin-camera-watchdog
    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${S}/maivin-camera-watchdog.service ${D}${systemd_system_unitdir}/maivin-camera-watchdog.service
    install -d ${D}${sysconfdir}/default
    install -m 0644 ${S}/maivin-camera-watchdog.default ${D}${sysconfdir}/default/maivin-camera-watchdog
}

SYSTEMD_SERVICE:${PN} = "maivin-camera-watchdog.service"
SYSTEMD_AUTO_ENABLE = "enable"

CONFFILES:${PN} = "${sysconfdir}/default/maivin-camera-watchdog"
FILES:${PN} += "${systemd_system_unitdir}/maivin-camera-watchdog.service"
