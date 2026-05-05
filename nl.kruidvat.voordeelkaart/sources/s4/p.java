package s4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Ls4/p;", "Ls4/b;", "<init>", "()V", "Lu4/k;", "b", "J", "a", "()J", "size", "Ll6/u;", "c", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "Ll6/e;", "d", "Ll6/e;", "getDensity", "()Ll6/e;", "density", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class p implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f67066a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final long size = u4.k.INSTANCE.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final l6.u layoutDirection = l6.u.Ltr;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final l6.e density = l6.g.a(1.0f, 1.0f);

    private p() {
    }

    @Override // s4.b
    public long a() {
        return size;
    }

    @Override // s4.b
    public l6.e getDensity() {
        return density;
    }

    @Override // s4.b
    public l6.u getLayoutDirection() {
        return layoutDirection;
    }
}
