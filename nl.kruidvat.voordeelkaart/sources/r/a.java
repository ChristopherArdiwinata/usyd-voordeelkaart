package r;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;

/* JADX INFO: loaded from: classes.dex */
public class a extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener {
    public Button A;
    public int B;
    public ImageView C;
    public LinearLayout D;
    public TextView E;
    public OTConfiguration F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f64007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f64008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Button f64009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Button f64010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Button f64011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f64012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q.a f64013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC0995a f64014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f64015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinearLayout f64016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinearLayout f64017k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f64018l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f64019m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f64020n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ImageView f64021o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageView f64022p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextView f64023q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f64024r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TextView f64025x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Button f64026y;

    /* JADX INFO: renamed from: r.a$a, reason: collision with other inner class name */
    public interface InterfaceC0995a {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        this.f64012f = getActivity();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x02f0  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r13, android.view.ViewGroup r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instruction units count: 1196
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.a.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z11) {
        if (view.getId() == ry.d.f66488f0) {
            o.d.l(z11, this.f64009c, this.f64013g.f62105f.f66831i);
        }
        if (view.getId() == ry.d.f66552n0) {
            o.d.l(z11, this.f64010d, this.f64013g.f62105f.f66832j);
        }
        if (view.getId() == ry.d.f66528k0) {
            o.d.l(z11, this.f64011e, this.f64013g.f62105f.f66833k);
        }
        if (view.getId() == ry.d.f66472d0) {
            o.d.l(z11, this.f64026y, this.f64013g.f62106g);
        }
        if (view.getId() == ry.d.f66469c5) {
            s.f fVar = this.f64013g.f62104e.f55402p;
            if (f.x.v(fVar.f66773h, false)) {
                o.d.l(z11, this.A, fVar);
            } else {
                Button button = this.A;
                String strC = this.f64013g.f62104e.c();
                if (z11) {
                    o.d.l(true, button, fVar);
                    button.setPaintFlags(button.getPaintFlags() & (-9));
                } else {
                    u(strC, button);
                }
            }
        }
        if (view.getId() == ry.d.f66461b5) {
            w(z11, this.f64013g.f62105f.f66831i);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (view.getId() == ry.d.f66488f0 && o.d.a(i11, keyEvent) == 21) {
            ((i) this.f64014h).m(11);
        }
        if (view.getId() == ry.d.f66552n0 && o.d.a(i11, keyEvent) == 21) {
            ((i) this.f64014h).m(12);
        }
        if (view.getId() == ry.d.f66528k0 && o.d.a(i11, keyEvent) == 21) {
            i iVar = (i) this.f64014h;
            iVar.getClass();
            OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
            e.b bVar = new e.b(5);
            bVar.f24617f = oTUIDisplayReason;
            iVar.f64116i.s(bVar, iVar.f64114g);
            iVar.K();
            iVar.I(1);
        }
        if (view.getId() == ry.d.f66461b5 && o.d.a(i11, keyEvent) == 21) {
            ((i) this.f64014h).m(13);
        }
        if (view.getId() == ry.d.f66469c5 && o.d.a(i11, keyEvent) == 21) {
            ((i) this.f64014h).m(16);
        }
        if (view.getId() != ry.d.f66472d0 || o.d.a(i11, keyEvent) != 21) {
            return false;
        }
        ((i) this.f64014h).m(15);
        return false;
    }

    public final void t(@NonNull TextView textView, @NonNull s.c cVar) {
        o.j jVar = new o.j();
        textView.setVisibility(0);
        textView.setTextColor(Color.parseColor(cVar.f66730c));
        String str = cVar.f66732e;
        if (str != null) {
            jVar.i(this.f64012f, textView, str);
        }
    }

    public final void u(String str, @NonNull Button button) {
        if (str != null && !c.b.n(str)) {
            button.setTextColor(Color.parseColor(str));
        }
        button.setPaintFlags(button.getPaintFlags() | 8);
        button.getBackground().setTint(Color.parseColor(this.f64013g.a()));
        button.setElevation(0.0f);
    }

    public final void v(@NonNull s.c cVar, @NonNull TextView textView) {
        textView.setVisibility(cVar.f66733f);
        textView.setTextColor(Color.parseColor(cVar.f66730c));
        new o.j().i(this.f64012f, textView, cVar.f66732e);
    }

    public final void w(boolean z11, s.f fVar) {
        GradientDrawable gradientDrawableB = o.d.b(z11, fVar.f66776k, fVar.f66774i, this.f64013g.a(), this.f64013g.f62105f.f66827e.f66730c, this.f64021o);
        if (!z11) {
            this.f64021o.getBackground().setTint(Color.parseColor(this.f64013g.f62105f.f66827e.f66730c));
            this.f64021o.getDrawable().setTint(Color.parseColor(this.f64013g.a()));
        } else if (!c.b.n(fVar.f66774i) && !c.b.n(fVar.f66775j)) {
            this.f64021o.getBackground().setTint(Color.parseColor(fVar.f66774i));
            this.f64021o.getDrawable().setTint(Color.parseColor(fVar.f66775j));
        }
        if (c.b.n(fVar.f66769d)) {
            return;
        }
        this.f64021o.setBackground(gradientDrawableB);
    }
}
