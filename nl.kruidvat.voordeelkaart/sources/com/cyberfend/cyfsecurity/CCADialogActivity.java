package com.cyberfend.cyfsecurity;

import a.u0;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class CCADialogActivity extends androidx.appcompat.app.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f14709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f14710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f14711c;

    /* JADX INFO: Incorrect field signature: Lshort; */
    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CircleProgressBar f14712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u0.b f14713e = new com.cyberfend.cyfsecurity.a(this);

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            u0.h().g();
        }
    }

    @Override // androidx.fragment.app.u, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(g.f14780a);
        setFinishOnTouchOutside(false);
        this.f14712d = (CircleProgressBar) findViewById(f.f14778c);
        String stringExtra = getIntent().getStringExtra(CircleProgressBar.h("ZF^/y@XGG"));
        String stringExtra2 = getIntent().getStringExtra(CircleProgressBar.h("ZF^/`L_XCFE"));
        String stringExtra3 = getIntent().getStringExtra(CircleProgressBar.h("ZF^/nHBHGM\u0000]sPVLD"));
        TextView textView = (TextView) findViewById(f.f14779d);
        this.f14709a = textView;
        textView.setText(stringExtra);
        TextView textView2 = (TextView) findViewById(f.f14777b);
        this.f14710b = textView2;
        textView2.setText(stringExtra2);
        Button button = (Button) findViewById(f.f14776a);
        this.f14711c = button;
        button.setText(stringExtra3);
        this.f14711c.setOnClickListener(new a());
        int intExtra = getIntent().getIntExtra(CircleProgressBar.h("MmzbH\toDNNR"), getResources().getColor(e.f14773a));
        this.f14711c.setTextColor(intExtra);
        this.f14712d.setProgressBarColor(intExtra);
        u0.h().i(this.f14713e);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
