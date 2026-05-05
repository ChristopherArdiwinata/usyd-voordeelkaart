package ml;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import org.json.JSONException;
import org.json.JSONObject;
import rl.d;
import sf.b;
import x60.r;

/* JADX INFO: compiled from: DefaultRedirectHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R$\u0010\u001f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0018\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001e¨\u0006 "}, d2 = {"Lml/a;", "Lml/b;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "f", "(Landroid/content/Context;Landroid/net/Uri;)Z", "h", "g", "i", "e", "data", "Lorg/json/JSONObject;", "c", "(Landroid/net/Uri;)Lorg/json/JSONObject;", "", "url", "Ll30/j0;", "a", "(Landroid/content/Context;Ljava/lang/String;)V", "Lkotlin/Function0;", "listener", "d", "(Lz30/a;)V", "b", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "onRedirectListener", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private WeakReference<z30.a<j0>> onRedirectListener;

    private final boolean e(Context context, Uri uri) {
        try {
            Intent data = new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").addFlags(268435456).setData(uri);
            s.h(data, "setData(...)");
            context.startActivity(data);
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (!companion.a().b(aVar)) {
                return true;
            }
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "launchBrowser - redirect successful with browser", null);
            return true;
        } catch (ActivityNotFoundException unused) {
            sf.a aVar2 = sf.a.DEBUG;
            b.Companion companion2 = sf.b.INSTANCE;
            if (!companion2.a().b(aVar2)) {
                return false;
            }
            String name2 = a.class.getName();
            s.f(name2);
            String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = r.I0(strC12, "Kt");
            }
            companion2.a().a(aVar2, "CO." + name2, "launchBrowser - could not do redirect on browser or there's no browser", null);
            return false;
        }
    }

    private final boolean f(Context context, Uri uri) {
        return Build.VERSION.SDK_INT >= 30 ? g(context, uri) : h(context, uri);
    }

    private final boolean g(Context context, Uri uri) {
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.BROWSABLE").addFlags(268436480);
        s.h(intentAddFlags, "addFlags(...)");
        try {
            context.startActivity(intentAddFlags);
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (!companion.a().b(aVar)) {
                return true;
            }
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "launchNativeApi30 - redirect successful with native app", null);
            return true;
        } catch (ActivityNotFoundException unused) {
            sf.a aVar2 = sf.a.DEBUG;
            b.Companion companion2 = sf.b.INSTANCE;
            if (!companion2.a().b(aVar2)) {
                return false;
            }
            String name2 = a.class.getName();
            s.f(name2);
            String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = r.I0(strC12, "Kt");
            }
            companion2.a().a(aVar2, "CO." + name2, "launchNativeApi30 - could not find native app to redirect with", null);
            return false;
        }
    }

    private final boolean h(Context context, Uri uri) {
        PackageManager packageManager = context.getPackageManager();
        Intent data = new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(Uri.fromParts("http", "", null));
        s.h(data, "setData(...)");
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(data, 0);
        s.h(listQueryIntentActivities, "queryIntentActivities(...)");
        ArrayList arrayList = new ArrayList(u.y(listQueryIntentActivities, 10));
        Iterator<T> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            arrayList.add(((ResolveInfo) it.next()).resolvePackageName);
        }
        Set setP1 = u.p1(arrayList);
        Intent intentAddCategory = new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.BROWSABLE");
        s.h(intentAddCategory, "addCategory(...)");
        List<ResolveInfo> listQueryIntentActivities2 = packageManager.queryIntentActivities(intentAddCategory, 0);
        s.h(listQueryIntentActivities2, "queryIntentActivities(...)");
        ArrayList arrayList2 = new ArrayList(u.y(listQueryIntentActivities2, 10));
        Iterator<T> it2 = listQueryIntentActivities2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ResolveInfo) it2.next()).resolvePackageName);
        }
        Set setO1 = u.o1(arrayList2);
        setO1.removeAll(setP1);
        if (setO1.isEmpty()) {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = a.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "launchNativeBeforeApi30 - could not find native app to redirect with", null);
            }
            return false;
        }
        intentAddCategory.addFlags(268435456);
        try {
            context.startActivity(intentAddCategory);
            sf.a aVar2 = sf.a.DEBUG;
            b.Companion companion2 = sf.b.INSTANCE;
            if (!companion2.a().b(aVar2)) {
                return true;
            }
            String name2 = a.class.getName();
            s.f(name2);
            String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = r.I0(strC12, "Kt");
            }
            companion2.a().a(aVar2, "CO." + name2, "launchNativeBeforeApi30 - redirect successful with native app", null);
            return true;
        } catch (ActivityNotFoundException unused) {
            sf.a aVar3 = sf.a.DEBUG;
            b.Companion companion3 = sf.b.INSTANCE;
            if (companion3.a().b(aVar3)) {
                String name3 = a.class.getName();
                s.f(name3);
                String strC13 = r.c1(r.g1(name3, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC13.length() != 0) {
                    name3 = r.I0(strC13, "Kt");
                }
                companion3.a().a(aVar3, "CO." + name3, "launchNativeBeforeApi30 - could not find native app to redirect with", null);
            }
            return false;
        }
    }

    private final boolean i(Context context, Uri uri) {
        boolean zC = d.f65953a.c(context, uri);
        if (zC) {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = a.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "launchWithCustomTabs - redirect successful with custom tabs", null);
                return zC;
            }
        } else {
            sf.a aVar2 = sf.a.DEBUG;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar2)) {
                String name2 = a.class.getName();
                s.f(name2);
                String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC12.length() != 0) {
                    name2 = r.I0(strC12, "Kt");
                }
                companion2.a().a(aVar2, "CO." + name2, "launchWithCustomTabs - device doesn't support custom tabs or chrome is disabled", null);
            }
        }
        return zC;
    }

    @Override // ml.b
    public void a(Context context, String url) {
        z30.a<j0> aVar;
        s.i(context, "context");
        if (url == null || url.length() == 0) {
            throw new ComponentException("Redirect URL is empty.", null, 2, null);
        }
        Uri uri = Uri.parse(url);
        s.f(uri);
        if (f(context, uri) || i(context, uri) || e(context, uri)) {
            WeakReference<z30.a<j0>> weakReference = this.onRedirectListener;
            if (weakReference == null || (aVar = weakReference.get()) == null) {
                return;
            }
            aVar.invoke();
            return;
        }
        sf.a aVar2 = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar2)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar2, "CO." + name, "Could not launch url", null);
        }
        throw new ComponentException("Launching redirect failed.", null, 2, null);
    }

    @Override // ml.b
    public void b() {
        WeakReference<z30.a<j0>> weakReference = this.onRedirectListener;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.onRedirectListener = null;
    }

    @Override // ml.b
    public JSONObject c(Uri data) {
        String encodedQuery;
        String queryParameter;
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "parseRedirectResult - " + data, null);
        }
        if (data == null) {
            throw new CheckoutException("Received a null redirect Uri", null, 2, null);
        }
        HashMap map = new HashMap();
        String queryParameter2 = data.getQueryParameter(StatusResponse.PAYLOAD);
        if (queryParameter2 != null) {
        }
        String queryParameter3 = data.getQueryParameter("redirectResult");
        if (queryParameter3 != null) {
        }
        String queryParameter4 = data.getQueryParameter("PaRes");
        if (queryParameter4 != null && (queryParameter = data.getQueryParameter("MD")) != null) {
            map.put("PaRes", queryParameter4);
            map.put("MD", queryParameter);
        }
        if (map.isEmpty() && (encodedQuery = data.getEncodedQuery()) != null) {
        }
        if (map.isEmpty()) {
            throw new CheckoutException("Error parsing redirect result, could not find any query parameters", null, 2, null);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            return jSONObject;
        } catch (JSONException e11) {
            throw new CheckoutException("Error creating redirect result.", e11);
        }
    }

    @Override // ml.b
    public void d(z30.a<j0> listener) {
        s.i(listener, "listener");
        this.onRedirectListener = new WeakReference<>(listener);
    }
}
