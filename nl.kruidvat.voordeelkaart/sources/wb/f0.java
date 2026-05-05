package wb;

import android.content.Context;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import wb.Extras;
import wb.d0;
import wb.s;

/* JADX INFO: compiled from: SingletonImageLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lwb/d0$a;", "a", "Lwb/d0$a;", "DefaultSingletonImageLoaderFactory", "Lwb/l$c;", "Ll30/j0;", "b", "Lwb/l$c;", "DefaultSingletonImageLoaderKey", "coil_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d0.a f83628a = new d0.a() { // from class: wb.e0
        @Override // wb.d0.a
        public final s a(Context context) {
            return f0.b(context);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Extras.c<l30.j0> f83629b = new Extras.c<>(l30.j0.f45804a);

    /* JADX INFO: Access modifiers changed from: private */
    public static final s b(Context context) {
        s.a aVar = new s.a(context);
        aVar.getExtras().b(f83629b, l30.j0.f45804a);
        return aVar.d();
    }
}
