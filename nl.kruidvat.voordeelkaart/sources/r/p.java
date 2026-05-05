package r;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p.m;

/* JADX INFO: loaded from: classes.dex */
public class p extends Fragment implements m.a, View.OnKeyListener, View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f64182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f64183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f64184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RecyclerView f64185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q.c f64186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q.d f64187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<String> f64188g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Button f64189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Button f64190i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p.m f64191j;

    public interface a {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f64183b = getActivity();
        this.f64186e = q.c.o();
        this.f64187f = q.d.d();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f64183b;
        int i11 = ry.e.B;
        if (new c.b().w(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.c(context, ry.g.f66702b));
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup, false);
        this.f64182a = (TextView) viewInflate.findViewById(ry.d.f66539l3);
        this.f64185d = (RecyclerView) viewInflate.findViewById(ry.d.f66523j3);
        this.f64190i = (Button) viewInflate.findViewById(ry.d.f66491f3);
        this.f64189h = (Button) viewInflate.findViewById(ry.d.f66483e3);
        this.f64182a.requestFocus();
        this.f64189h.setOnKeyListener(this);
        this.f64190i.setOnKeyListener(this);
        this.f64189h.setOnFocusChangeListener(this);
        this.f64190i.setOnFocusChangeListener(this);
        String strR = this.f64186e.r();
        o.d.l(false, this.f64189h, this.f64186e.f62139i.f66880y);
        o.d.l(false, this.f64190i, this.f64186e.f62139i.f66880y);
        this.f64182a.setText("Filter SDK List");
        this.f64182a.setTextColor(Color.parseColor(strR));
        try {
            this.f64190i.setText(this.f64187f.f62148d);
            this.f64189h.setText(this.f64187f.f62147c);
            if (this.f64188g == null) {
                this.f64188g = new ArrayList();
            }
            this.f64191j = new p.m(this.f64187f.a(), this.f64186e.r(), this.f64188g, this);
            this.f64185d.setLayoutManager(new LinearLayoutManager(this.f64183b));
            this.f64185d.setAdapter(this.f64191j);
            return viewInflate;
        } catch (Exception e11) {
            OTLogger.a(6, "TVVendorListFilter", "error while populating SDK List fields" + e11.getMessage());
            return viewInflate;
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z11) {
        if (view.getId() == ry.d.f66491f3) {
            o.d.l(z11, this.f64190i, this.f64186e.f62139i.f66880y);
        }
        if (view.getId() == ry.d.f66483e3) {
            o.d.l(z11, this.f64189h, this.f64186e.f62139i.f66880y);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (view.getId() == ry.d.f66491f3 && o.d.a(i11, keyEvent) == 21) {
            this.f64191j.f59159g = new ArrayList();
            this.f64191j.j();
            this.f64188g = new ArrayList();
        }
        if (view.getId() == ry.d.f66483e3 && o.d.a(i11, keyEvent) == 21) {
            a aVar = this.f64184c;
            List<String> list = this.f64188g;
            r rVar = (r) aVar;
            rVar.f64203k = list;
            s.f fVar = rVar.f64197e.f62151g;
            if (list.isEmpty()) {
                rVar.C.getDrawable().setTint(Color.parseColor(fVar.f66767b));
            } else {
                rVar.C.getDrawable().setTint(Color.parseColor(fVar.c()));
            }
            p.p pVar = rVar.f64204l;
            pVar.f59176g = list;
            List<JSONObject> listD = pVar.D();
            p.p pVar2 = rVar.f64204l;
            pVar2.f59177h = 0;
            pVar2.j();
            rVar.z(listD);
        }
        if (i11 == 4 && keyEvent.getAction() == 1) {
            ((r) this.f64184c).m(23);
        }
        return false;
    }
}
