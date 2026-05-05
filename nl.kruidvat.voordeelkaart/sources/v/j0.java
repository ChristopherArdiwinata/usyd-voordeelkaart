package v;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import java.util.Map;
import t.m;

/* JADX INFO: loaded from: classes.dex */
public class j0 extends com.google.android.material.bottomsheet.b implements m.a, View.OnClickListener, m.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f76801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView f76802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Button f76803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.material.bottomsheet.a f76804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t.m f76805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RelativeLayout f76806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f76807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RelativeLayout f76808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public OTPublishersHeadlessSDK f76809j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f76810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Map<String, String> f76811l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Map<String, String> f76812m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public s.d0 f76813n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public OTConfiguration f76814o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f76815p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public w.b f76816q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f76817r;

    public interface a {
        void a(@NonNull Map<String, String> map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean A(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        if (!w.b.g(i11, keyEvent)) {
            return false;
        }
        this.f76812m = this.f76811l;
        dismiss();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        this.f76804e = aVar;
        this.f76816q.a(this.f76807h, aVar);
        this.f76804e.setCancelable(false);
        this.f76804e.setCanceledOnTouchOutside(false);
        this.f76804e.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: v.i0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i11, KeyEvent keyEvent) {
                return this.f76797a.A(dialogInterface2, i11, keyEvent);
            }
        });
    }

    @Override // m.a
    public void m(int i11) {
        if (i11 == 1) {
            this.f76810k.a(this.f76805f.C());
            dismiss();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == ry.d.f66512i0) {
            this.f76810k.a(this.f76805f.C());
            dismiss();
        } else if (id2 == ry.d.f66618v2) {
            this.f76812m = this.f76811l;
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f76816q.a(this.f76807h, this.f76804e);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.f76809j == null) {
            dismiss();
        }
        androidx.fragment.app.u activity = getActivity();
        if (w.b.i(activity, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: v.h0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f76767a.z(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x022f A[Catch: JSONException -> 0x0243, TryCatch #1 {JSONException -> 0x0243, blocks: (B:78:0x0225, B:79:0x0229, B:81:0x022f, B:83:0x023f), top: B:153:0x0225 }] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r18, android.view.ViewGroup r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instruction units count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.j0.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
