package r;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class o extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener {
    public e.a A;
    public OTPublishersHeadlessSDK B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f64162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f64163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f64164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f64165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f64166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RelativeLayout f64167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CardView f64168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CardView f64169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f64170i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinearLayout f64171j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f64172k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public JSONObject f64173l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CheckBox f64174m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CheckBox f64175n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CheckBox f64176o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a f64177p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public q.c f64178q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ScrollView f64179r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f64180x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f64181y;

    public interface a {
    }

    public void a() {
        View view;
        if (this.f64168g.getVisibility() == 0) {
            view = this.f64168g;
        } else {
            this.f64165d.setFocusableInTouchMode(true);
            if (c.b.n(this.f64165d.getText().toString())) {
                return;
            } else {
                view = this.f64165d;
            }
        }
        view.requestFocus();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f64172k = getContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x01c7  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r13, android.view.ViewGroup r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instruction units count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.o.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z11) {
        if (view.getId() == ry.d.E5) {
            if (z11) {
                s.f fVar = this.f64178q.f62139i.f66880y;
                t(fVar.f66775j, fVar.f66774i);
                this.f64168g.setCardElevation(6.0f);
            } else {
                t(this.f64178q.r(), this.f64180x);
                this.f64168g.setCardElevation(1.0f);
            }
        }
        if (view.getId() == ry.d.F5) {
            if (!z11) {
                v(this.f64178q.r(), this.f64180x);
                this.f64169h.setCardElevation(1.0f);
            } else {
                s.f fVar2 = this.f64178q.f62139i.f66880y;
                v(fVar2.f66775j, fVar2.f66774i);
                this.f64169h.setCardElevation(6.0f);
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (i11 == 4 && keyEvent.getAction() == 1) {
            ((r) this.f64177p).m(23);
        }
        if (o.d.a(i11, keyEvent) == 24) {
            ((r) this.f64177p).m(24);
        }
        if (this.f64178q.t()) {
            if (view.getId() == ry.d.E5 && o.d.a(i11, keyEvent) == 21) {
                boolean z11 = !this.f64174m.isChecked();
                this.f64174m.setChecked(z11);
                u(z11);
            }
        } else if (view.getId() == ry.d.E5 && o.d.a(i11, keyEvent) == 21) {
            if (!this.f64175n.isChecked()) {
                u(true);
                this.f64175n.setChecked(true);
                this.f64176o.setChecked(false);
            }
        } else if (view.getId() == ry.d.F5 && o.d.a(i11, keyEvent) == 21 && !this.f64176o.isChecked()) {
            u(false);
            this.f64175n.setChecked(false);
            this.f64176o.setChecked(true);
        }
        return false;
    }

    public final void t(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        androidx.core.widget.c.d(this.f64174m, new ColorStateList(iArr, iArr2));
        androidx.core.widget.c.d(this.f64175n, new ColorStateList(iArr, iArr2));
        this.f64163b.setTextColor(Color.parseColor(str));
        this.f64166e.setTextColor(Color.parseColor(str));
        this.f64170i.setBackgroundColor(Color.parseColor(str2));
    }

    public final void u(boolean z11) {
        this.B.updateSDKConsentStatus(this.f64181y, z11);
        String str = this.f64181y;
        e.b bVar = new e.b(24);
        bVar.f24613b = str;
        bVar.f24614c = z11 ? 1 : 0;
        e.a aVar = this.A;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final void v(String str, String str2) {
        androidx.core.widget.c.d(this.f64176o, new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.f64164c.setTextColor(Color.parseColor(str));
        this.f64166e.setTextColor(Color.parseColor(str));
        this.f64171j.setBackgroundColor(Color.parseColor(str2));
    }
}
