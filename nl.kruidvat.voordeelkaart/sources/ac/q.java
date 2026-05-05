package ac;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ExifOrientationStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \t2\u00020\u0001:\u0001\tJ!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lac/q;", "", "", "mimeType", "Ljf0/g;", "source", "", "e", "(Ljava/lang/String;Ljf0/g;)Z", "a", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f1519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f1516b = new q() { // from class: ac.n
        @Override // ac.q
        public final boolean e(String str, jf0.g gVar) {
            return q.f(str, gVar);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f1517c = new q() { // from class: ac.o
        @Override // ac.q
        public final boolean e(String str, jf0.g gVar) {
            return q.g(str, gVar);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f1518d = new q() { // from class: ac.p
        @Override // ac.q
        public final boolean e(String str, jf0.g gVar) {
            return q.c(str, gVar);
        }
    };

    /* JADX INFO: renamed from: ac.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExifOrientationStrategy.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\u0001R\u0017\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\u0001¨\u0006\t"}, d2 = {"Lac/q$a;", "", "<init>", "()V", "Lac/q;", "IGNORE", "Lac/q;", "RESPECT_PERFORMANCE", "RESPECT_ALL", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f1519a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean c(String str, jf0.g gVar) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean f(String str, jf0.g gVar) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean g(String str, jf0.g gVar) {
        if (str != null) {
            return kotlin.jvm.internal.s.e(str, "image/jpeg") || kotlin.jvm.internal.s.e(str, "image/webp") || kotlin.jvm.internal.s.e(str, "image/heic") || kotlin.jvm.internal.s.e(str, "image/heif");
        }
        return false;
    }

    boolean e(String mimeType, jf0.g source);
}
