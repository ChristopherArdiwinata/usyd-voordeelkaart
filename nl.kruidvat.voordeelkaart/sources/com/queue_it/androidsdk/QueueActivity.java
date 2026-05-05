package com.queue_it.androidsdk;

import android.app.Activity;
import android.os.Bundle;
import m10.c;

/* JADX INFO: loaded from: classes5.dex */
public class QueueActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f21585a = new c(this);

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f21585a.h().e()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f21585a.i(bundle);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.f21585a.f();
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f21585a.k(bundle);
    }
}
