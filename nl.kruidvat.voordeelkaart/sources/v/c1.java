package v;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import java.util.ArrayList;
import java.util.List;
import t.s;

/* JADX INFO: loaded from: classes.dex */
public class c1 extends com.google.android.material.bottomsheet.b implements View.OnClickListener, s.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f76640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView f76641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Button f76642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.material.bottomsheet.a f76643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t.s f76644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RelativeLayout f76645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f76646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RelativeLayout f76647i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public OTPublishersHeadlessSDK f76648j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f76649k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List<String> f76650l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<String> f76651m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public s.z f76652n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f76653o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public OTConfiguration f76654p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public w.b f76655q;

    public interface a {
        void a(@NonNull List<String> list, boolean z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean A(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        if (!w.b.g(i11, keyEvent)) {
            return false;
        }
        this.f76651m = this.f76650l;
        dismiss();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        this.f76643e = aVar;
        this.f76655q.a(this.f76646h, aVar);
        this.f76643e.setCancelable(false);
        this.f76643e.setCanceledOnTouchOutside(false);
        this.f76643e.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: v.b1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i11, KeyEvent keyEvent) {
                return this.f76622a.A(dialogInterface2, i11, keyEvent);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == ry.d.f66512i0) {
            this.f76649k.a(this.f76644f.f70232f, this.f76644f.f70232f.isEmpty());
            dismiss();
        } else if (id2 == ry.d.f66618v2) {
            this.f76651m = this.f76650l;
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f76655q.a(this.f76646h, this.f76643e);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.f76648j == null) {
            dismiss();
        }
        androidx.fragment.app.u activity = getActivity();
        if (w.b.i(activity, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (c.b.n(string)) {
                string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
                if (!c.b.n(string2)) {
                    str = string2;
                }
                if (!str.equals(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN)) {
                    return;
                }
            }
            OTLogger.a(3, "OneTrust", "set theme to OT defined theme ");
            setStyle(0, ry.g.f66701a);
        }
    }

    @Override // com.google.android.material.bottomsheet.b, androidx.appcompat.app.o, androidx.fragment.app.o
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: v.a1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f76618a.z(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        Typeface otTypeFaceMap2;
        Context context = getContext();
        this.f76646h = context;
        this.f76655q = new w.b();
        int iB = o.j.b(context, this.f76654p);
        w.e eVar = new w.e();
        eVar.c(this.f76646h, iB, this.f76648j);
        this.f76652n = eVar.f82114a;
        Context context2 = this.f76646h;
        int i11 = ry.e.f66660f;
        if (new c.b().w(context2)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.c(context2, ry.g.f66702b));
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(ry.d.f66625w1);
        this.f76641c = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.f76641c.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f76640b = (TextView) viewInflate.findViewById(ry.d.f66618v2);
        this.f76647i = (RelativeLayout) viewInflate.findViewById(ry.d.A1);
        this.f76642d = (Button) viewInflate.findViewById(ry.d.f66512i0);
        this.f76645g = (RelativeLayout) viewInflate.findViewById(ry.d.f66617v1);
        this.f76653o = viewInflate.findViewById(ry.d.E6);
        this.f76642d.setOnClickListener(this);
        this.f76640b.setOnClickListener(this);
        t.s sVar = new t.s(eVar.e(f.x.i(eVar.f82115b)), this.f76651m, this.f76654p, eVar, this);
        this.f76644f = sVar;
        this.f76641c.setAdapter(sVar);
        s.z zVar = this.f76652n;
        if (zVar != null) {
            String str = zVar.f66883a;
            this.f76645g.setBackgroundColor(Color.parseColor(str));
            this.f76647i.setBackgroundColor(Color.parseColor(str));
            s.c cVar = this.f76652n.f66893k;
            TextView textView = this.f76640b;
            textView.setText(cVar.f66732e);
            s.m mVar = cVar.f66728a;
            OTConfiguration oTConfiguration = this.f76654p;
            String str2 = mVar.f66791d;
            if (c.b.n(str2) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
                int style = mVar.f66790c;
                if (style == -1 && (typeface = textView.getTypeface()) != null) {
                    style = typeface.getStyle();
                }
                textView.setTypeface(!c.b.n(mVar.f66788a) ? Typeface.create(mVar.f66788a, style) : Typeface.create(textView.getTypeface(), style));
            } else {
                textView.setTypeface(otTypeFaceMap2);
            }
            if (!c.b.n(mVar.f66789b)) {
                textView.setTextSize(Float.parseFloat(mVar.f66789b));
            }
            if (!c.b.n(cVar.f66730c)) {
                textView.setTextColor(Color.parseColor(cVar.f66730c));
            }
            if (!c.b.n(cVar.f66729b)) {
                o.j.q(textView, Integer.parseInt(cVar.f66729b));
            }
            s.f fVar = this.f76652n.f66895m;
            Button button = this.f76642d;
            button.setText(fVar.a());
            s.m mVar2 = fVar.f66766a;
            OTConfiguration oTConfiguration2 = this.f76654p;
            String str3 = mVar2.f66791d;
            if (c.b.n(str3) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str3)) == null) {
                int style2 = mVar2.f66790c;
                if (style2 == -1 && (typeface2 = button.getTypeface()) != null) {
                    style2 = typeface2.getStyle();
                }
                button.setTypeface(!c.b.n(mVar2.f66788a) ? Typeface.create(mVar2.f66788a, style2) : Typeface.create(button.getTypeface(), style2));
            } else {
                button.setTypeface(otTypeFaceMap);
            }
            if (!c.b.n(mVar2.f66789b)) {
                button.setTextSize(Float.parseFloat(mVar2.f66789b));
            }
            if (!c.b.n(fVar.c())) {
                button.setTextColor(Color.parseColor(fVar.c()));
            }
            o.j.h(this.f76646h, button, fVar, fVar.f66767b, fVar.f66769d);
            String str4 = this.f76652n.f66884b;
            if (!c.b.n(str4)) {
                this.f76653o.setBackgroundColor(Color.parseColor(str4));
            }
        }
        return viewInflate;
    }
}
