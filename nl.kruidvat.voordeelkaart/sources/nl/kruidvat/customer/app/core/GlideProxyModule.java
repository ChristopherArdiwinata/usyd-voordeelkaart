package nl.kruidvat.customer.app.core;

import android.content.Context;
import com.adyen.threeds2.R;
import com.bumptech.glide.Registry;
import com.bumptech.glide.integration.okhttp3.b;
import if0.a;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pn.h;
import ve0.z;

/* JADX INFO: compiled from: GlideProxyModule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lnl/kruidvat/customer/app/core/GlideProxyModule;", "Lyn/a;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/bumptech/glide/b;", "glide", "Lcom/bumptech/glide/Registry;", "registry", "Ll30/j0;", "a", "(Landroid/content/Context;Lcom/bumptech/glide/b;Lcom/bumptech/glide/Registry;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GlideProxyModule extends yn.a {
    @Override // yn.c
    public void a(Context context, com.bumptech.glide.b glide, Registry registry) {
        s.i(context, "context");
        s.i(glide, "glide");
        s.i(registry, "registry");
        z.a aVar = new z.a();
        if0.a aVar2 = new if0.a(null, 1, null);
        aVar2.b(a.EnumC0547a.NONE);
        aVar.L().add(aVar2);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.e(30L, timeUnit);
        aVar.M(60L, timeUnit);
        aVar.O(60L, timeUnit);
        registry.r(h.class, InputStream.class, new b.a(aVar.c()));
    }
}
