/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.lineageparts.statusbar;

import android.os.Bundle;
import android.provider.Settings;

import androidx.preference.ListPreference;

import org.lineageos.lineageparts.R;
import org.lineageos.lineageparts.SettingsPreferenceFragment;

/** Settings of the battery ring drawn around the front camera. */
public class BatteryRingSettings extends SettingsPreferenceFragment {

    private static final String KEY_COLOR = "lineage_battery_ring_color";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        addPreferencesFromResource(R.xml.battery_ring_settings);
        getActivity().setTitle(R.string.battery_ring_enable_title);

        // Stored in Settings.Secure, read by SystemUI
        final ListPreference color = findPreference(KEY_COLOR);
        if (color != null) {
            color.setValue(String.valueOf(Settings.Secure.getInt(
                    getContentResolver(), KEY_COLOR, 0)));
            color.setOnPreferenceChangeListener((preference, newValue) -> {
                Settings.Secure.putInt(getContentResolver(), KEY_COLOR,
                        Integer.parseInt((String) newValue));
                return true;
            });
        }
    }
}
