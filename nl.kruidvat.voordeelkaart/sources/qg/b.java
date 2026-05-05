package qg;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import ol.c0;
import ol.f;
import ol.h;

/* JADX INFO: compiled from: EContextViewProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\r¨\u0006\u000f"}, d2 = {"Lqg/b;", "Lol/f;", "<init>", "()V", "", "b", "I", "a", "()I", "buttonTextResId", "Lol/c0;", "c", "Lol/c0;", "()Lol/c0;", "viewProvider", "econtext_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f63189a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final int buttonTextResId = f.INSTANCE.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final c0 viewProvider = d.f63192a;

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
        return f.b.a(this);
    }
}
