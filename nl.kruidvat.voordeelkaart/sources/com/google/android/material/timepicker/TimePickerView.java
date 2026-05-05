package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.timepicker.ClockHandView;
import xr.g;
import xr.i;

/* JADX INFO: loaded from: classes4.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Chip f18565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Chip f18566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ClockHandView f18567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ClockFaceView f18568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MaterialButtonToggleGroup f18569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View.OnClickListener f18570f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.c(TimePickerView.this);
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.d(TimePickerView.this);
            return false;
        }
    }

    class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GestureDetector f18573a;

        c(GestureDetector gestureDetector) {
            this.f18573a = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f18573a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    interface d {
    }

    interface e {
    }

    public TimePickerView(Context context) {
        this(context, null);
    }

    static /* synthetic */ e c(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    static /* synthetic */ d d(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    private void e() {
        Chip chip = this.f18565a;
        int i11 = g.f87937b0;
        chip.setTag(i11, 12);
        this.f18566b.setTag(i11, 10);
        this.f18565a.setOnClickListener(this.f18570f);
        this.f18566b.setOnClickListener(this.f18570f);
        this.f18565a.setAccessibilityClassName("android.view.View");
        this.f18566b.setAccessibilityClassName("android.view.View");
    }

    private void f() {
        c cVar = new c(new GestureDetector(getContext(), new b()));
        this.f18565a.setOnTouchListener(cVar);
        this.f18566b.setOnTouchListener(cVar);
    }

    private void g(Chip chip, boolean z11) {
        chip.setChecked(z11);
        chip.setAccessibilityLiveRegion(z11 ? 2 : 0);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View view, int i11) {
        super.onVisibilityChanged(view, i11);
        if (view == this && i11 == 0) {
            this.f18566b.sendAccessibilityEvent(8);
        }
    }

    public void setActiveSelection(int i11) {
        g(this.f18565a, i11 == 12);
        g(this.f18566b, i11 == 10);
    }

    public void setAnimateOnTouchUp(boolean z11) {
        this.f18567c.setAnimateOnTouchUp(z11);
    }

    public void setHandRotation(float f11) {
        this.f18567c.setHandRotation(f11);
    }

    public void setHourClickDelegate(androidx.core.view.a aVar) {
        ViewCompat.j0(this.f18565a, aVar);
    }

    public void setMinuteHourDelegate(androidx.core.view.a aVar) {
        ViewCompat.j0(this.f18566b, aVar);
    }

    public void setOnActionUpListener(ClockHandView.b bVar) {
        this.f18567c.setOnActionUpListener(bVar);
    }

    public void setValues(String[] strArr, int i11) {
        this.f18568d.setValues(strArr, i11);
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setHandRotation(float f11, boolean z11) {
        this.f18567c.setHandRotation(f11, z11);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18570f = new a();
        LayoutInflater.from(context).inflate(i.f87988l, this);
        this.f18568d = (ClockFaceView) findViewById(g.f87954k);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(g.f87960n);
        this.f18569e = materialButtonToggleGroup;
        materialButtonToggleGroup.q(new MaterialButtonToggleGroup.b() { // from class: com.google.android.material.timepicker.f
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.b
            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i12, boolean z11) {
                this.f18588a.getClass();
            }
        });
        this.f18565a = (Chip) findViewById(g.f87964q);
        this.f18566b = (Chip) findViewById(g.f87962o);
        this.f18567c = (ClockHandView) findViewById(g.f87956l);
        f();
        e();
    }
}
