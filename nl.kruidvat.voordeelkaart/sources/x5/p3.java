package x5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import x5.p3;

/* JADX INFO: compiled from: TextInclusionStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lx5/p3;", "", "Lu4/g;", "textBounds", "rect", "", "a", "(Lu4/g;Lu4/g;)Z", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f85935a;

    /* JADX INFO: renamed from: x5.p3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TextInclusionStrategy.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u0010"}, d2 = {"Lx5/p3$a;", "", "<init>", "()V", "Lx5/p3;", "b", "Lx5/p3;", "g", "()Lx5/p3;", "AnyOverlap", "c", "getContainsAll", "ContainsAll", "d", "h", "ContainsCenter", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f85935a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final p3 AnyOverlap = new p3() { // from class: x5.m3
            @Override // x5.p3
            public final boolean a(u4.g gVar, u4.g gVar2) {
                return p3.Companion.d(gVar, gVar2);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static final p3 ContainsAll = new p3() { // from class: x5.n3
            @Override // x5.p3
            public final boolean a(u4.g gVar, u4.g gVar2) {
                return p3.Companion.e(gVar, gVar2);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private static final p3 ContainsCenter = new p3() { // from class: x5.o3
            @Override // x5.p3
            public final boolean a(u4.g gVar, u4.g gVar2) {
                return p3.Companion.f(gVar, gVar2);
            }
        };

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean d(u4.g gVar, u4.g gVar2) {
            return gVar.p(gVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean e(u4.g gVar, u4.g gVar2) {
            return !gVar2.o() && gVar.getLeft() >= gVar2.getLeft() && gVar.getRight() <= gVar2.getRight() && gVar.getTop() >= gVar2.getTop() && gVar.getBottom() <= gVar2.getBottom();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean f(u4.g gVar, u4.g gVar2) {
            return gVar2.b(gVar.g());
        }

        public final p3 g() {
            return AnyOverlap;
        }

        public final p3 h() {
            return ContainsCenter;
        }
    }

    boolean a(u4.g textBounds, u4.g rect);
}
