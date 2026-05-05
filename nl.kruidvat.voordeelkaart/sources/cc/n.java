package cc;

import ac.v;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import cc.j;
import com.adyen.threeds2.R;
import jf0.z;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import lc.Options;
import sc.w;
import wb.h0;
import wb.i0;
import x60.r;

/* JADX INFO: compiled from: ResourceUriFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcc/n;", "Lcc/j;", "Lwb/h0;", "data", "Llc/m;", "options", "<init>", "(Lwb/h0;Llc/m;)V", "", "b", "(Lwb/h0;)Ljava/lang/Void;", "Lcc/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwb/h0;", "Llc/m;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h0 data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: compiled from: ResourceUriFetcher.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcc/n$a;", "Lcc/j$a;", "Lwb/h0;", "<init>", "()V", "data", "", "c", "(Lwb/h0;)Z", "Llc/m;", "options", "Lwb/s;", "imageLoader", "Lcc/j;", "b", "(Lwb/h0;Llc/m;Lwb/s;)Lcc/j;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements j.a<h0> {
        private final boolean c(h0 data) {
            return s.e(data.getCom.adyen.checkout.components.core.paymentmethod.CardPaymentMethod.PAYMENT_METHOD_TYPE java.lang.String(), "android.resource");
        }

        @Override // cc.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(h0 data, Options options, wb.s imageLoader) {
            if (c(data)) {
                return new n(data, options);
            }
            return null;
        }
    }

    public n(h0 h0Var, Options options) {
        this.data = h0Var;
        this.options = options;
    }

    private final Void b(h0 data) {
        throw new IllegalStateException("Invalid android.resource URI: " + data);
    }

    @Override // cc.j
    public Object a(Continuation<? super i> continuation) {
        Integer numV;
        String authority = this.data.getAuthority();
        if (authority != null) {
            if (r.q0(authority)) {
                authority = null;
            }
            if (authority != null) {
                String str = (String) u.G0(i0.f(this.data));
                if (str == null || (numV = r.v(str)) == null) {
                    b(this.data);
                    throw new KotlinNothingValueException();
                }
                int iIntValue = numV.intValue();
                Context context = this.options.getContext();
                Resources resources = s.e(authority, context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                String strB = w.f68827a.b(typedValue.string.toString());
                if (!s.e(strB, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    return new SourceFetchResult(v.a(z.c(z.j(resources.openRawResource(iIntValue, typedValue2))), this.options.getFileSystem(), new ac.w(authority, iIntValue, typedValue2.density)), strB, ac.h.DISK);
                }
                Drawable drawableC = s.e(authority, context.getPackageName()) ? sc.d.c(context, iIntValue) : sc.d.f(context, resources, iIntValue);
                boolean zJ = sc.h0.j(drawableC);
                if (zJ) {
                    drawableC = new BitmapDrawable(context.getResources(), sc.h.f68803a.a(drawableC, lc.h.g(this.options), this.options.getSize(), this.options.getScale(), this.options.getPrecision() == mc.c.INEXACT));
                }
                return new ImageFetchResult(wb.v.c(drawableC), zJ, ac.h.DISK);
            }
        }
        b(this.data);
        throw new KotlinNothingValueException();
    }
}
