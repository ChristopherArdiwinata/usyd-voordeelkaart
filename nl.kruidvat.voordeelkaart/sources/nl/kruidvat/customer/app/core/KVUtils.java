package nl.kruidvat.customer.app.core;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.Html;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import f10.WaitingRoomConfiguration;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: KVUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Lnl/kruidvat/customer/app/core/KVUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "imageUrl", "b", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "string", "j", "(Ljava/lang/String;)Ljava/lang/String;", "Laa0/a;", "configKey", "d", "(Landroid/content/Context;Laa0/a;)Ljava/lang/String;", "", "a", "(Landroid/content/Context;Laa0/a;)Z", "e", "()Ljava/lang/String;", "link", "i", "(Landroid/content/Context;Ljava/lang/String;)Z", "Landroid/net/Uri;", "uri", "h", "(Landroid/content/Context;Landroid/net/Uri;)Z", "", "numItems", "Landroidx/recyclerview/widget/LinearLayoutManager;", "c", "(Landroid/content/Context;I)Landroidx/recyclerview/widget/LinearLayoutManager;", "Lja0/a;", "f", "(Landroid/content/Context;)Lja0/a;", "Lf10/a;", "g", "(Landroid/content/Context;)Lf10/a;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class KVUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final KVUtils f52869a = new KVUtils();

    private KVUtils() {
    }

    public static final boolean a(Context context, aa0.a configKey) {
        if (context != null && configKey != null) {
            try {
                Boolean bool = (Boolean) KVApp.INSTANCE.a(context, configKey);
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    public static final String b(Context context, String imageUrl) {
        if (imageUrl != null && r.V(imageUrl, "http", false, 2, null)) {
            return imageUrl;
        }
        if (imageUrl == null || !(!r.q0(imageUrl)) || context == null) {
            return null;
        }
        String strD = d(context, aa0.a.BaseUrlImages);
        if (!TextUtils.isEmpty(strD)) {
            strD = strD != null ? r.P(strD, "{lang}", b.c(), false, 4, null) : null;
        }
        return strD + imageUrl;
    }

    public static final String d(Context context, aa0.a configKey) {
        if (configKey != null) {
            Object objA = KVApp.INSTANCE.a(context, configKey);
            if (objA instanceof String) {
                return (String) objA;
            }
        }
        return "";
    }

    public static final String e() {
        return "Kruidvat/6.7.0 ANDROID/" + Build.VERSION.RELEASE;
    }

    public static final String j(String string) {
        if (string == null || string.length() == 0) {
            return "";
        }
        try {
            return Html.fromHtml(yi0.a.a(string, bj0.b.e())).toString();
        } catch (Exception unused) {
            return string;
        }
    }

    public final LinearLayoutManager c(final Context context, final int numItems) {
        s.i(context, "context");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: nl.kruidvat.customer.app.core.KVUtils$getQuickLinkBoxedCarouselLayoutManager$1
            @Override // androidx.recyclerview.widget.RecyclerView.q
            public boolean B(RecyclerView.r layoutParams) {
                s.i(layoutParams, "layoutParams");
                if (numItems <= 0) {
                    return true;
                }
                ((ViewGroup.MarginLayoutParams) layoutParams).width = y0() / numItems;
                return true;
            }
        };
        linearLayoutManager.O2(0);
        return linearLayoutManager;
    }

    public final ja0.a f(Context context) {
        s.i(context, "context");
        Object objA = KVApp.INSTANCE.a(context, aa0.a.WaitingRoomConfiguration);
        if (objA == null) {
            return null;
        }
        String json = new Gson().toJson(objA);
        if (json == null) {
            json = "";
        }
        return (ja0.a) new Gson().fromJson(json, ja0.a.class);
    }

    public final WaitingRoomConfiguration g(Context context) {
        s.i(context, "context");
        try {
            String json = new Gson().toJson(KVApp.INSTANCE.a(context, aa0.a.WaitingRoomConfiguration));
            if (json == null) {
                json = "";
            }
            ja0.a aVar = (ja0.a) new Gson().fromJson(json, ja0.a.class);
            return new WaitingRoomConfiguration(String.valueOf(aVar != null ? aVar.getApiBaseURL() : null), String.valueOf(aVar != null ? aVar.getWebBaseURL() : null), aVar != null ? aVar.getSiteID() : null, b.c(), aVar != null ? aVar.getBackgroundDelayRefresh() : 5000L, e());
        } catch (Exception unused) {
            return new WaitingRoomConfiguration(null, null, null, null, 5000L, e());
        }
    }

    public final boolean h(Context context, Uri uri) {
        String path;
        String scheme;
        String host;
        String scheme2;
        String host2;
        s.i(context, "context");
        if (uri == null || (path = uri.getPath()) == null || (scheme = uri.getScheme()) == null || (host = uri.getHost()) == null) {
            return false;
        }
        List list = (List) KVApp.INSTANCE.a(context, aa0.a.PaymentReturnUrls);
        Object obj = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Uri uri2 = Uri.parse((String) next);
                String path2 = uri2.getPath();
                if (path2 != null && (scheme2 = uri2.getScheme()) != null && (host2 = uri2.getHost()) != null && r.Z(path, path2, true) && s.e(scheme, scheme2) && s.e(host, host2)) {
                    obj = next;
                    break;
                }
            }
            obj = (String) obj;
        }
        return obj != null;
    }

    public final boolean i(Context context, String link) {
        s.i(context, "context");
        if (link == null) {
            return false;
        }
        try {
            return h(context, Uri.parse(link));
        } catch (Exception unused) {
            return false;
        }
    }
}
