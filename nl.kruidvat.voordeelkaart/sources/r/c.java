package r;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f64030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f64031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f64032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RelativeLayout f64033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CardView f64034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearLayout f64035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearLayout f64036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f64037h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public OTPublishersHeadlessSDK f64038i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public JSONObject f64039j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f64040k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public q.c f64041l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CheckBox f64042m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e.a f64043n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f64044o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ScrollView f64045p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f64046q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public q.e f64047r;

    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(CompoundButton compoundButton, boolean z11) {
        String strTrim = this.f64039j.optString("id").trim();
        this.f64038i.updateVendorConsent("google", strTrim, z11);
        if (this.f64044o) {
            e.b bVar = new e.b(15);
            bVar.f24613b = strTrim;
            bVar.f24614c = z11 ? 1 : 0;
            e.a aVar = this.f64043n;
            if (aVar != null) {
                aVar.a(bVar);
            } else {
                OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
        ((c0) this.f64040k).getClass();
    }

    public void a() {
        TextView textView = this.f64031b;
        if (textView != null && !c.b.n(textView.getText().toString())) {
            this.f64031b.requestFocus();
            return;
        }
        CardView cardView = this.f64034e;
        if (cardView != null) {
            cardView.requestFocus();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f64037h = getContext();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f64037h;
        int i11 = ry.e.N;
        if (new c.b().w(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.c(context, ry.g.f66702b));
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup, false);
        this.f64047r = q.e.a();
        u(viewInflate);
        this.f64036g.setVisibility(8);
        this.f64047r.b(this.f64039j);
        this.f64041l = q.c.o();
        this.f64045p.setSmoothScrollingEnabled(true);
        this.f64030a.setText(this.f64047r.f62155c);
        this.f64031b.setText(this.f64047r.f62157e);
        this.f64032c.setText(this.f64041l.c(false));
        this.f64034e.setVisibility(0);
        this.f64044o = false;
        this.f64042m.setChecked(this.f64039j.optInt(OTVendorUtils.CONSENT_TYPE) == 1);
        this.f64046q = new o.d().c(this.f64041l.k());
        String strR = this.f64041l.r();
        this.f64030a.setTextColor(Color.parseColor(strR));
        this.f64031b.setTextColor(Color.parseColor(strR));
        this.f64033d.setBackgroundColor(Color.parseColor(this.f64041l.k()));
        this.f64034e.setCardElevation(1.0f);
        w(strR, this.f64046q);
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z11) {
        TextView textView;
        String strR;
        CardView cardView;
        float f11;
        if (view.getId() == ry.d.R5) {
            if (z11) {
                s.f fVar = this.f64041l.f62139i.f66880y;
                w(fVar.f66775j, fVar.f66774i);
                cardView = this.f64034e;
                f11 = 6.0f;
            } else {
                w(this.f64041l.r(), this.f64046q);
                cardView = this.f64034e;
                f11 = 1.0f;
            }
            cardView.setCardElevation(f11);
        }
        if (view.getId() == ry.d.D6) {
            if (z11) {
                this.f64031b.setBackgroundColor(Color.parseColor(this.f64041l.f62139i.f66880y.f66774i));
                textView = this.f64031b;
                strR = this.f64041l.f62139i.f66880y.f66775j;
            } else {
                this.f64031b.setBackgroundColor(Color.parseColor(this.f64046q));
                textView = this.f64031b;
                strR = this.f64041l.r();
            }
            textView.setTextColor(Color.parseColor(strR));
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (view.getId() == ry.d.R5 && o.d.a(i11, keyEvent) == 21) {
            this.f64044o = true;
            this.f64042m.setChecked(!r0.isChecked());
        }
        if (view.getId() == ry.d.D6 && o.d.a(i11, keyEvent) == 21) {
            o.d dVar = new o.d();
            androidx.fragment.app.u activity = getActivity();
            q.e eVar = this.f64047r;
            dVar.d(activity, eVar.f62156d, eVar.f62157e, this.f64041l.f62139i.f66880y);
        }
        if (i11 == 4 && keyEvent.getAction() == 1) {
            ((c0) this.f64040k).m(23);
        }
        if (o.d.a(i11, keyEvent) != 24) {
            return false;
        }
        ((c0) this.f64040k).m(24);
        return true;
    }

    public final void u(@NonNull View view) {
        this.f64030a = (TextView) view.findViewById(ry.d.f66622v6);
        this.f64031b = (TextView) view.findViewById(ry.d.D6);
        this.f64033d = (RelativeLayout) view.findViewById(ry.d.f66550m6);
        this.f64034e = (CardView) view.findViewById(ry.d.R5);
        this.f64035f = (LinearLayout) view.findViewById(ry.d.f66502g6);
        this.f64036g = (LinearLayout) view.findViewById(ry.d.f66534k6);
        this.f64032c = (TextView) view.findViewById(ry.d.f66494f6);
        this.f64042m = (CheckBox) view.findViewById(ry.d.U5);
        this.f64045p = (ScrollView) view.findViewById(ry.d.f66464c0);
        this.f64042m.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: r.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f64028a.v(compoundButton, z11);
            }
        });
        this.f64034e.setOnKeyListener(this);
        this.f64034e.setOnFocusChangeListener(this);
        this.f64031b.setOnKeyListener(this);
        this.f64031b.setOnFocusChangeListener(this);
    }

    public final void w(String str, String str2) {
        androidx.core.widget.c.d(this.f64042m, new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.f64032c.setTextColor(Color.parseColor(str));
        this.f64035f.setBackgroundColor(Color.parseColor(str2));
    }
}
