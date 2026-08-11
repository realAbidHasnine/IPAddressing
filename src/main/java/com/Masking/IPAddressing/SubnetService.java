package com.Masking.IPAddressing;

import org.apache.commons.net.util.SubnetUtils;
import org.springframework.stereotype.Service;

@Service
public class SubnetService {

    public String getSubnetDetails(String cidr) {
        try {
            SubnetUtils utils = new SubnetUtils(cidr);
            utils.setInclusiveHostCount(false);
            SubnetUtils.SubnetInfo info = utils.getInfo();

            return String.format("""
                    
                    --- Subnet Information for %s ---
                    IP Address      : %s
                    Subnet Mask     : %s
                    Network Address : %s
                    Broadcast       : %s
                    Total Usable IPs: %d
                    Usable Range    : %s to %s
                    ----------------------------------------
                    """,
                    cidr, info.getAddress(), info.getNetmask(), info.getNetworkAddress(),
                    info.getBroadcastAddress(), info.getAddressCountLong(),
                    info.getLowAddress(), info.getHighAddress());

        } catch (IllegalArgumentException e) {
            return "Error: Invalid CIDR format. Please use format like 192.168.1.0/24";
        }
    }
}