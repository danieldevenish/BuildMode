package xyz.nucker.buildmode.buildmode.LicenseSystem;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.UUID;

public class AdvancedLicense {

    private final String licenseKey;
    private final Plugin plugin;
    private final String validationServer;
    private LogType logType = LogType.NORMAL;
    private String securityKey = "YecoF0I6M05thxLeokoHuW8iUhTdIUInjkfF";
    private boolean debug = false;

    public AdvancedLicense(final String licenseKey, final String validationServer, final Plugin plugin) {
        this.licenseKey = licenseKey;
        this.plugin = plugin;
        this.validationServer = validationServer;
    }

    public AdvancedLicense setSecurityKey(final String securityKey) {
        this.securityKey = securityKey;
        return this;
    }

    public AdvancedLicense setConsoleLog(final LogType logType) {
        this.logType = logType;
        return this;
    }

    public AdvancedLicense debug() {
		this.debug = true;
        return this;
    }

    public boolean register() {
        log(0, "[]==========[License-System]==========[]");
        log(0, "Connecting to License-Server...");
        final ValidationType vt = isValid();
        if (vt == ValidationType.VALID) {
            log(1, "License valid!");
            log(0, "[]==========[License-System]==========[]");
            return true;
        } else {
            log(1, "License is NOT valid!");
            log(1, "Failed as a result of " + vt.toString());
            log(1, "Disabling plugin!");
            log(0, "[]==========[License-System]==========[]");


            Bukkit.getScheduler().cancelTasks(this.plugin);
            Bukkit.getPluginManager().disablePlugin(this.plugin);
            return false;
        }
    }

    public boolean isValidSimple() {
        return (isValid() == ValidationType.VALID);
    }

    private String requestServer(final String v1, final String v2) throws IOException {
        final URL url = new URL(this.validationServer + "?v1=" + v1 + "&v2=" + v2 + "&pl=" + this.plugin.getName());
        final HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.setRequestProperty("User-Agent", "Mozilla/5.0");

        final int responseCode = con.getResponseCode();
        if (this.debug) {
            System.out.println("\nSending 'GET' request to URL : " + url);
            System.out.println("Response Code : " + responseCode);
        }

        try (final BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
            String inputLine;
            final StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }

            return response.toString();
        }
    }

    public ValidationType isValid() {
        final String rand = toBinary(UUID.randomUUID().toString());
        final String sKey = toBinary(this.securityKey);
        final String key = toBinary(this.licenseKey);

        try {
            final String response = requestServer(AdvancedLicense.xor(rand, sKey), AdvancedLicense.xor(rand, key));

            try {
                return ValidationType.valueOf(response);
            } catch (final IllegalArgumentException exc) {
                final String respRand = AdvancedLicense.xor(AdvancedLicense.xor(response, key), sKey);
                if (rand.substring(0, respRand.length()).equals(respRand)) {
					return ValidationType.VALID;
				} else {
					return ValidationType.WRONG_RESPONSE;
				}
            }
        } catch (final IOException e) {
            if (this.debug) {
				e.printStackTrace();
			}
            return ValidationType.PAGE_ERROR;
        }
    }


    //
    // Cryptographic
    //

    private static String xor(final String s1, final String s2) {
        final StringBuilder result = new StringBuilder();
        for (int i = 0; i < (Math.min(s1.length(), s2.length())); i++) {
			result.append(Byte.parseByte("" + s1.charAt(i)) ^ Byte.parseByte(s2.charAt(i) + ""));
		}
        return result.toString();
    }

    //
    // Enums
    //

    public enum LogType {
        NORMAL, LOW, NONE
	}

    public enum ValidationType {
        WRONG_RESPONSE, PAGE_ERROR, URL_ERROR, KEY_OUTDATED, KEY_NOT_FOUND, NOT_VALID_IP, INVALID_PLUGIN, VALID
	}

    //
    // Binary methods
    //

    private String toBinary(final String s) {
        final byte[] bytes = s.getBytes();
        final StringBuilder binary = new StringBuilder();
        for (final byte b : bytes) {
            int val = b;
            for (int i = 0; i < 8; i++) {
                binary.append((val & 128) == 0 ? 0 : 1);
                val <<= 1;
            }
        }
        return binary.toString();
    }

    //
    // Console-Log
    //

    private void log(final int type, final String message) {
        if (this.logType == LogType.NONE || (this.logType == LogType.LOW && type == 0)) {
			return;
		}
        System.out.println(message);
    }
}
