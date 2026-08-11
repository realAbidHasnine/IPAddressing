package com.Masking.IPAddressing;

import org.springframework.shell.core.command.annotation.Argument;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.annotation.CommandGroup;

@CommandGroup(name = "Subnet")
public class SubnetCommands {

    private final SubnetService subnetService;

    public SubnetCommands(SubnetService subnetService) {
        this.subnetService = subnetService;
    }

    @Command(name = "calc", description = "Calculate subnet details for a given IP/CIDR")
    public String calc(@Argument(index = 0) String cidr) {
        return subnetService.getSubnetDetails(cidr);
    }
}