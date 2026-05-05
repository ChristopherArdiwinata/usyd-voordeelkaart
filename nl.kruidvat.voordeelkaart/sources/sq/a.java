package sq;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.LinkedList;
import kq.e0;
import sq.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T extends c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f69300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f69301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedList f69302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f69303d = new f(this);

    public static void j(@NonNull FrameLayout frameLayout) {
        com.google.android.gms.common.a aVarN = com.google.android.gms.common.a.n();
        Context context = frameLayout.getContext();
        int iG = aVarN.g(context);
        String strC = e0.c(context, iG);
        String strE = e0.e(context, iG);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strC);
        linearLayout.addView(textView);
        Intent intentB = aVarN.b(context, iG, null);
        if (intentB != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strE);
            linearLayout.addView(button);
            button.setOnClickListener(new h(context, intentB));
        }
    }

    private final void o(int i11) {
        while (!this.f69302c.isEmpty() && ((k) this.f69302c.getLast()).a() >= i11) {
            this.f69302c.removeLast();
        }
    }

    private final void p(Bundle bundle, k kVar) {
        c cVar = this.f69300a;
        if (cVar != null) {
            kVar.b(cVar);
            return;
        }
        if (this.f69302c == null) {
            this.f69302c = new LinkedList();
        }
        this.f69302c.add(kVar);
        if (bundle != null) {
            Bundle bundle2 = this.f69301b;
            if (bundle2 == null) {
                this.f69301b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        a(this.f69303d);
    }

    protected abstract void a(@NonNull e<T> eVar);

    @NonNull
    public T b() {
        return (T) this.f69300a;
    }

    public void c(Bundle bundle) {
        p(bundle, new g(this, bundle));
    }

    public void d() {
        c cVar = this.f69300a;
        if (cVar != null) {
            cVar.onDestroy();
        } else {
            o(1);
        }
    }

    public void e() {
        c cVar = this.f69300a;
        if (cVar != null) {
            cVar.onLowMemory();
        }
    }

    public void f() {
        c cVar = this.f69300a;
        if (cVar != null) {
            cVar.onPause();
        } else {
            o(5);
        }
    }

    public void g() {
        p(null, new j(this));
    }

    public void h() {
        p(null, new i(this));
    }

    public void i() {
        c cVar = this.f69300a;
        if (cVar != null) {
            cVar.k();
        } else {
            o(4);
        }
    }

    final /* synthetic */ c k() {
        return this.f69300a;
    }

    final /* synthetic */ void l(c cVar) {
        this.f69300a = cVar;
    }

    final /* synthetic */ void m(Bundle bundle) {
        this.f69301b = null;
    }

    final /* synthetic */ LinkedList n() {
        return this.f69302c;
    }
}
