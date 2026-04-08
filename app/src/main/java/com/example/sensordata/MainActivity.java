package com.example.sensordata;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements SensorEventListener {


    private SensorManager sensorManager;


    private Sensor accelerometer;
    private Sensor lightSensor;
    private Sensor proximitySensor;


    private TextView tvAccelerometer;
    private TextView tvLight;
    private TextView tvProximity;
    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        tvAccelerometer = findViewById(R.id.tvAccelerometer);
        tvLight         = findViewById(R.id.tvLight);
        tvProximity     = findViewById(R.id.tvProximity);
        tvStatus        = findViewById(R.id.tvStatus);


        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);


        accelerometer  = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        lightSensor    = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);
        proximitySensor = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY);


        StringBuilder missing = new StringBuilder();
        if (accelerometer  == null) missing.append("Accelerometer not found!\n");
        if (lightSensor    == null) missing.append("Light sensor not found!\n");
        if (proximitySensor == null) missing.append("Proximity sensor not found!\n");
        if (missing.length() > 0)  tvStatus.setText(missing.toString().trim());
    }


    @Override
    protected void onResume() {
        super.onResume();
        if (accelerometer != null)
            sensorManager.registerListener(this, accelerometer,
                    SensorManager.SENSOR_DELAY_NORMAL);

        if (lightSensor != null)
            sensorManager.registerListener(this, lightSensor,
                    SensorManager.SENSOR_DELAY_NORMAL);

        if (proximitySensor != null)
            sensorManager.registerListener(this, proximitySensor,
                    SensorManager.SENSOR_DELAY_NORMAL);
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        switch (event.sensor.getType()) {

            case Sensor.TYPE_ACCELEROMETER:
                float x = event.values[0];
                float y = event.values[1];
                float z = event.values[2];
                tvAccelerometer.setText(
                        String.format("X: %.2f m/s²\nY: %.2f m/s²\nZ: %.2f m/s²", x, y, z));
                break;

            case Sensor.TYPE_LIGHT:
                float lux = event.values[0];
                tvLight.setText(String.format("Lux: %.1f lx", lux));
                break;

            case Sensor.TYPE_PROXIMITY:
                float distance = event.values[0];
                String nearFar = (distance < proximitySensor.getMaximumRange())
                        ? "NEAR" : "FAR";
                tvProximity.setText(
                        String.format("Distance: %.1f cm (%s)", distance, nearFar));
                break;
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }
}