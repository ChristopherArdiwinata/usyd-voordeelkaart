package rl;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r0.a;
import r0.b;

/* JADX INFO: compiled from: CustomTabsLauncher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u0004\u0018\u00010\t*\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lrl/d;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lr0/a;", "b", "(Landroid/content/Context;)Lr0/a;", "", "attribute", "a", "(Landroid/content/Context;I)Ljava/lang/Integer;", "Landroid/net/Uri;", "uri", "", "c", "(Landroid/content/Context;Landroid/net/Uri;)Z", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f65953a = new d();

    private d() {
    }

    private final Integer a(Context context, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(kl.i.f44874q, new int[]{i11});
        s.h(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(0, -1));
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        typedArrayObtainStyledAttributes.recycle();
        return numValueOf;
    }

    private final r0.a b(Context context) {
        Integer numA = a(context, kl.b.f44798d);
        Integer numA2 = a(context, kl.b.f44797c);
        Integer numA3 = a(context, kl.b.f44795a);
        Integer numA4 = a(context, kl.b.f44796b);
        a.C0996a c0996a = new a.C0996a();
        if (numA != null) {
            c0996a.e(numA.intValue());
        }
        if (numA2 != null) {
            c0996a.d(numA2.intValue());
        }
        if (numA3 != null) {
            c0996a.b(numA3.intValue());
        }
        if (numA4 != null) {
            c0996a.c(numA4.intValue());
        }
        r0.a aVarA = c0996a.a();
        s.h(aVarA, "build(...)");
        return aVarA;
    }

    public final boolean c(Context context, Uri uri) {
        s.i(context, "context");
        s.i(uri, "uri");
        try {
            new b.e().g(true).d(b(context)).a().b(context, uri);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }
}
