metadata {
    definition (name: "Marantz HDMI Controller", namespace: "custom", author: "Eric Wang") {
        capability "Switch"

        command "setHDMI", [[name:"Output",type:"ENUM", description:"HDMI Output", constraints:["1","2","3"]]]
    }
}

preferences {
    input name: "marantzIP", type: "text", title: "Marantz IP Address", required: true
}

def setHDMI(output) {
    def url = "https://${marantzIP}:10443/ajax/video/set_config?type=4&data=%3CHDMIVideoOutput%3E${output}%3C%2FHDMIVideoOutput%3E"

    try {
        httpGet([uri: url, ignoreSSLIssues: true]) { response ->
            log.debug "HDMI set to output ${output}"
        }
    } catch (Exception e) {
        log.error "Error setting HDMI: ${e}"
    }
}
