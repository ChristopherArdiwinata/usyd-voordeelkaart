package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.List;
import n7.g;
import yr.i;

/* JADX INFO: compiled from: BaseMotionStrategy.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f17737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final ExtendedFloatingActionButton f17738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<Animator.AnimatorListener> f17739c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.floatingactionbutton.a f17740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f17741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f17742f;

    /* JADX INFO: compiled from: BaseMotionStrategy.java */
    class a extends Property<ExtendedFloatingActionButton, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(yr.b.a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.f17688l2.getColorForState(extendedFloatingActionButton.getDrawableState(), b.this.f17738b.f17688l2.getDefaultColor()))));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f11) {
            int colorForState = extendedFloatingActionButton.f17688l2.getColorForState(extendedFloatingActionButton.getDrawableState(), b.this.f17738b.f17688l2.getDefaultColor());
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (yr.b.a(0.0f, Color.alpha(colorForState) / 255.0f, f11.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f11.floatValue() == 1.0f) {
                extendedFloatingActionButton.M(extendedFloatingActionButton.f17688l2);
            } else {
                extendedFloatingActionButton.M(colorStateListValueOf);
            }
        }
    }

    b(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton, com.google.android.material.floatingactionbutton.a aVar) {
        this.f17738b = extendedFloatingActionButton;
        this.f17737a = extendedFloatingActionButton.getContext();
        this.f17740d = aVar;
    }

    @NonNull
    AnimatorSet b(@NonNull i iVar) {
        ArrayList arrayList = new ArrayList();
        if (iVar.j("opacity")) {
            arrayList.add(iVar.f("opacity", this.f17738b, View.ALPHA));
        }
        if (iVar.j("scale")) {
            arrayList.add(iVar.f("scale", this.f17738b, View.SCALE_Y));
            arrayList.add(iVar.f("scale", this.f17738b, View.SCALE_X));
        }
        if (iVar.j(OTUXParamsKeys.OT_UX_WIDTH)) {
            arrayList.add(iVar.f(OTUXParamsKeys.OT_UX_WIDTH, this.f17738b, ExtendedFloatingActionButton.f17673q2));
        }
        if (iVar.j(OTUXParamsKeys.OT_UX_HEIGHT)) {
            arrayList.add(iVar.f(OTUXParamsKeys.OT_UX_HEIGHT, this.f17738b, ExtendedFloatingActionButton.f17674r2));
        }
        if (iVar.j("paddingStart")) {
            arrayList.add(iVar.f("paddingStart", this.f17738b, ExtendedFloatingActionButton.f17675s2));
        }
        if (iVar.j("paddingEnd")) {
            arrayList.add(iVar.f("paddingEnd", this.f17738b, ExtendedFloatingActionButton.f17676t2));
        }
        if (iVar.j("labelOpacity")) {
            arrayList.add(iVar.f("labelOpacity", this.f17738b, new a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        yr.c.a(animatorSet, arrayList);
        return animatorSet;
    }

    public final i c() {
        i iVar = this.f17742f;
        if (iVar != null) {
            return iVar;
        }
        if (this.f17741e == null) {
            this.f17741e = i.d(this.f17737a, l());
        }
        return (i) g.g(this.f17741e);
    }

    @Override // com.google.android.material.floatingactionbutton.f
    @NonNull
    public final List<Animator.AnimatorListener> f() {
        return this.f17739c;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public final void g(i iVar) {
        this.f17742f = iVar;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public i i() {
        return this.f17742f;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void k() {
        this.f17740d.b();
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void m() {
        this.f17740d.b();
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public AnimatorSet n() {
        return b(c());
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void onAnimationStart(Animator animator) {
        this.f17740d.c(animator);
    }
}
