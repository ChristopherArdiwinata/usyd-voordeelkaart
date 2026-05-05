package af;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import ol.c0;
import ol.h;

/* JADX INFO: compiled from: CashAppPayViewProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0010¨\u0006\u0012"}, d2 = {"Laf/b;", "Lol/f;", "<init>", "()V", "Lol/c0;", "b", "Lol/c0;", "()Lol/c0;", "viewProvider", "", "c", "I", "a", "()I", "buttonTextResId", "Lol/h;", "()Lol/h;", "buttonViewProvider", "cashapppay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements ol.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f2047a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final c0 viewProvider = d.f2050a;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final int buttonTextResId = ol.f.INSTANCE.a();

    private b() {
    }

    @Override // ol.f
    /* JADX INFO: renamed from: a */
    public int getButtonTextResId() {
        return buttonTextResId;
    }

    @Override // ol.j
    /* JADX INFO: renamed from: b */
    public c0 getViewProvider() {
        return viewProvider;
    }

    @Override // ol.f
    public h c() {
        return new a();
    }
}
