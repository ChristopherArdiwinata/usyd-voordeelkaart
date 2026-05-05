package ir;

import android.content.Context;
import android.os.Bundle;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class e extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f39988a;

    public e(@NonNull Context context) {
        super(context);
        this.f39988a = new r(this, context, null);
        setClickable(true);
    }

    public void a(@NonNull h hVar) {
        kq.q.e("getMapAsync() must be called on the main thread");
        kq.q.m(hVar, "callback must not be null.");
        this.f39988a.q(hVar);
    }

    public void b(Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            r rVar = this.f39988a;
            rVar.c(bundle);
            if (rVar.b() == null) {
                sq.a.j(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public void c() {
        this.f39988a.d();
    }

    public void d() {
        this.f39988a.e();
    }

    public void e() {
        this.f39988a.f();
    }

    public void f() {
        this.f39988a.g();
    }

    public void g() {
        this.f39988a.h();
    }

    public void h() {
        this.f39988a.i();
    }

    public e(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f39988a = new r(this, context, GoogleMapOptions.y(context, attributeSet));
        setClickable(true);
    }

    public e(@NonNull Context context, @NonNull AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f39988a = new r(this, context, GoogleMapOptions.y(context, attributeSet));
        setClickable(true);
    }

    public e(@NonNull Context context, GoogleMapOptions googleMapOptions) {
        super(context);
        this.f39988a = new r(this, context, googleMapOptions);
        setClickable(true);
    }
}
