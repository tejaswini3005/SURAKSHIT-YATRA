package com.dass.dassapp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;
import java.util.UUID;

public class BluetoothActivity extends AppCompatActivity {

    private static final int REQUEST_ENABLE_BT = 1;
    private static final int REQUEST_DISCOVER_BT = 2;
    private static final int REQUEST_DISABLE_BT = 3; // New permission request code

    TextView mStatusBlueTv;
    Button mOnBtn, mOffBtn, mDiscoverBtn, mPairedBtn;
    ListView mPairedListView;

    BluetoothAdapter mBlueAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bluetooth);

        mStatusBlueTv = findViewById(R.id.statusBluetoothTv);
        mOnBtn = findViewById(R.id.onBtn);
        mOffBtn = findViewById(R.id.offBtn);
        mDiscoverBtn = findViewById(R.id.discoverableBtn);
        mPairedBtn = findViewById(R.id.pairedBtn);
        mPairedListView = findViewById(R.id.pairedListView);

        mBlueAdapter = BluetoothAdapter.getDefaultAdapter();
      //  Button mConnectBtn = findViewById(R.id.connectBtn);

        /*mConnectBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                connectToBluetoothDevice();
            }
        });*/

        if (mBlueAdapter == null) {
            showToast("Bluetooth is not available on this device.");
        }

        if (mBlueAdapter.isEnabled()) {
            mStatusBlueTv.setText("Bluetooth is On");
        } else {
            mStatusBlueTv.setText("Bluetooth is Off");
        }

        mOnBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                enableBluetooth();
            }
        });

        mOffBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                disableBluetooth();
            }
        });

        mDiscoverBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                makeDiscoverable();
            }
        });

        mPairedBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                listPairedDevices();
            }
        });
    }

    private void connectToBluetoothDevice() {
        if (mBlueAdapter.isEnabled()) {
            String deviceAddress = "XX:XX:XX:XX:XX:XX"; // Replace with the actual MAC address of your device
            BluetoothDevice remoteDevice = mBlueAdapter.getRemoteDevice(deviceAddress);

            try {
                BluetoothSocket socket = remoteDevice.createRfcommSocketToServiceRecord(UUID.fromString("00001101-0000-1000-8000-00805F9B34FB"));
                socket.connect();
                // Connection successful, use the socket for data transfer
            } catch (IOException e) {
                e.printStackTrace();
                showToast("Failed to connect to the device");
            }
        } else {
            showToast("Turn on Bluetooth to connect to a device.");
        }
    }

    private void enableBluetooth() {
        if (!mBlueAdapter.isEnabled()) {
            Intent enableIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
            startActivityForResult(enableIntent, REQUEST_ENABLE_BT);
        }
    }

    private void disableBluetooth() {
        if (mBlueAdapter.isEnabled()) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_ADMIN)
                    == PackageManager.PERMISSION_GRANTED) {
                mBlueAdapter.disable();
            } else {
                // Request BLUETOOTH_ADMIN permission
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.BLUETOOTH_ADMIN},
                        REQUEST_DISABLE_BT);
            }
        }
    }

    private void makeDiscoverable() {
        Intent discoverableIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_DISCOVERABLE);
        discoverableIntent.putExtra(BluetoothAdapter.EXTRA_DISCOVERABLE_DURATION, 300);
        startActivityForResult(discoverableIntent, REQUEST_DISCOVER_BT);
    }

    private void listPairedDevices() {
        if (mBlueAdapter.isEnabled()) {
            Set<BluetoothDevice> pairedDevices = mBlueAdapter.getBondedDevices();
            ArrayList<String> deviceList = new ArrayList<>();
            for (BluetoothDevice device : pairedDevices) {
                deviceList.add(device.getName() + "\n" + device.getAddress());
            }
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, deviceList);
            mPairedListView.setAdapter(adapter);
        } else {
            showToast("Turn on Bluetooth to get paired devices.");
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_ENABLE_BT) {
            if (resultCode == RESULT_OK) {
                mStatusBlueTv.setText("Bluetooth is On");
            } else {
                showToast("Bluetooth activation denied.");
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_DISABLE_BT) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                mBlueAdapter.disable();
            } else {
                showToast("Bluetooth admin permission denied.");
            }
        }
    }
}
