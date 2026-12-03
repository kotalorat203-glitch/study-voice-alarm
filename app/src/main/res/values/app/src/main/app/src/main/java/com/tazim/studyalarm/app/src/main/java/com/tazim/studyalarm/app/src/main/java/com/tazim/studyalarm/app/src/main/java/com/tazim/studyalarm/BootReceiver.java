package com.tazim.studyalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        SyllabusData.syncAndGetTodayPlan(context);
        AlarmScheduler.scheduleAllAlarms(context);
    }
}
