package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.p;

/* JADX INFO: renamed from: l5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AlignmentLine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, d2 = {"Ll5/a;", "", "position1", "position2", "c", "(Ll5/a;II)I", "Ll5/q;", "a", "Ll5/q;", "()Ll5/q;", "FirstBaseline", "b", "LastBaseline", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2374b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C2434q f45897a = new C2434q(a.f45899b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C2434q f45898b = new C2434q(C0655b.f45900b);

    /* JADX INFO: renamed from: l5.b$a */
    /* JADX INFO: compiled from: AlignmentLine.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends p implements z30.p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f45899b = new a();

        a() {
            super(2, b40.a.class, "min", "min(II)I", 1);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            return m(num.intValue(), num2.intValue());
        }

        public final Integer m(int i11, int i12) {
            return Integer.valueOf(Math.min(i11, i12));
        }
    }

    /* JADX INFO: renamed from: l5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AlignmentLine.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class C0655b extends p implements z30.p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0655b f45900b = new C0655b();

        C0655b() {
            super(2, b40.a.class, "max", "max(II)I", 1);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            return m(num.intValue(), num2.intValue());
        }

        public final Integer m(int i11, int i12) {
            return Integer.valueOf(Math.max(i11, i12));
        }
    }

    public static final C2434q a() {
        return f45897a;
    }

    public static final C2434q b() {
        return f45898b;
    }

    public static final int c(AbstractC2370a abstractC2370a, int i11, int i12) {
        return abstractC2370a.a().invoke(Integer.valueOf(i11), Integer.valueOf(i12)).intValue();
    }
}
