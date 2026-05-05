package ui;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import ol.c0;
import ol.e;
import ol.h;

/* JADX INFO: compiled from: OnlineBankingViewProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lui/b;", "Lol/e;", "<init>", "()V", "Lol/c0;", "b", "Lol/c0;", "()Lol/c0;", "viewProvider", "", "c", "I", "a", "()I", "buttonTextResId", "online-banking-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements ol.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f76200a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final c0 viewProvider = g.f76211a;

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
        return e.a.a(this);
    }
}
