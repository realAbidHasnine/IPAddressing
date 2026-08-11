package com.Masking.IPAddressing;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.shell.test.ShellAssertions;
import org.springframework.shell.test.ShellTestClient;
import org.springframework.shell.test.autoconfigure.ShellTest;
import org.springframework.test.context.ContextConfiguration;

@ShellTest
@ContextConfiguration(classes = IpAddressingApplication.class)
public class SubnetCommandsTest {

    @Autowired
    private ShellTestClient client;

    @Test
    void calcReturnsSubnetDetails() throws Exception {
        ShellAssertions.assertThat(client.sendCommand("calc 192.168.1.1/24"))
                .containsText("192.168.1.1")
                .containsText("255.255.255.0")
                .containsText("Broadcast");
    }

    @Test
    void invalidCidrReturnsError() throws Exception {
        ShellAssertions.assertThat(client.sendCommand("calc notanip"))
                .containsText("Error: Invalid CIDR format");
    }
}