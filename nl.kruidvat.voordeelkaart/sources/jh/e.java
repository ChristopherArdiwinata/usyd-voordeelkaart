package jh;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import ol.c0;

/* JADX INFO: compiled from: GooglePayViewProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u000f¨\u0006\u0011"}, d2 = {"Ljh/e;", "Lol/f;", "<init>", "()V", "", "b", "I", "a", "()I", "buttonTextResId", "Lol/h;", "c", "()Lol/h;", "buttonViewProvider", "Lol/c0;", "()Lol/c0;", "viewProvider", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements ol.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f42191a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final int buttonTextResId = ol.f.INSTANCE.a();

    private e() {
    }

    @Override // ol.f
    /* JADX INFO: renamed from: a */
    public int getButtonTextResId() {
        return buttonTextResId;
    }

    @Override // ol.j
    /* JADX INFO: renamed from: b */
    public c0 getViewProvider() {
        return new i();
    }

    @Override // ol.f
    public ol.h c() {
        return new d();
    }
}
