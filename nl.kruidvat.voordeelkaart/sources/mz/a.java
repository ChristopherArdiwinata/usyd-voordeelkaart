package mz;

import android.content.Context;
import com.adyen.threeds2.R;
import hc.l;
import jc.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import lc.g;
import nc.g;
import ve0.b0;
import ve0.d0;
import ve0.w;
import ve0.z;
import wb.h;
import wb.h0;
import wb.s;

/* JADX INFO: compiled from: GandalfUIImageLoader.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/content/Context;", "context", "", "userAgent", "Lwb/s;", "a", "(Landroid/content/Context;Ljava/lang/String;)Lwb/s;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: mz.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lve0/w$a;", "chain", "Lve0/d0;", "intercept", "(Lve0/w$a;)Lve0/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class C0752a implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f50140a;

        public C0752a(String str) {
            this.f50140a = str;
        }

        @Override // ve0.w
        public final d0 intercept(w.a chain) {
            s.i(chain, "chain");
            b0.a aVarH = chain.getRequest().h();
            lk0.a.INSTANCE.a("Called user agent " + this.f50140a, new Object[0]);
            aVarH.d("user-agent", this.f50140a);
            return chain.a(aVarH.b());
        }
    }

    public static final wb.s a(Context context, String userAgent) {
        s.i(context, "context");
        s.i(userAgent, "userAgent");
        l.a aVarG = c.g(new z.a().a(new C0752a(userAgent)).c());
        s.a aVarA = g.a(new s.a(context), true);
        h.a aVar = new h.a();
        aVar.h(aVarG, o0.c(h0.class));
        aVar.g(new g.b(false, false, false, 7, null));
        return aVarA.h(aVar.p()).d();
    }
}
