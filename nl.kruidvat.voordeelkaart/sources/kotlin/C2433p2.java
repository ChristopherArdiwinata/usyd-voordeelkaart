package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u;
import u4.e;
import z30.p;

/* JADX INFO: renamed from: l5.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ruler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\rB%\b\u0002\u0012\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ'\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0010¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Ll5/p2;", "Ll5/a2;", "Lkotlin/Function2;", "Ll5/s1$a;", "", "calculation", "<init>", "(Lz30/p;)V", "()V", "coordinate", "Ll5/a0;", "sourceCoordinates", "targetCoordinates", "a", "(FLl5/a0;Ll5/a0;)F", "b", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2433p2 extends AbstractC2373a2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l5.p2$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Ruler.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\t\u0010\bJ'\u0010\u000e\u001a\u00020\u00052\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Ll5/p2$a;", "", "<init>", "()V", "", "Ll5/p2;", "rulers", "b", "([Ll5/p2;)Ll5/p2;", "c", "Lkotlin/Function2;", "Ll5/s1$a;", "", "calculation", "a", "(Lz30/p;)Ll5/p2;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: l5.p2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Ruler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll5/s1$a;", "", "defaultValue", "a", "(Ll5/s1$a;F)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class C0658a extends u implements p<AbstractC2444s1.a, Float, Float> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2433p2[] f46080b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0658a(C2433p2[] c2433p2Arr) {
                super(2);
                this.f46080b = c2433p2Arr;
            }

            public final Float a(AbstractC2444s1.a aVar, float f11) {
                return Float.valueOf(C2377b2.b(aVar, true, this.f46080b, f11));
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Float invoke(AbstractC2444s1.a aVar, Float f11) {
                return a(aVar, f11.floatValue());
            }
        }

        /* JADX INFO: renamed from: l5.p2$a$b */
        /* JADX INFO: compiled from: Ruler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll5/s1$a;", "", "defaultValue", "a", "(Ll5/s1$a;F)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class b extends u implements p<AbstractC2444s1.a, Float, Float> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2433p2[] f46081b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(C2433p2[] c2433p2Arr) {
                super(2);
                this.f46081b = c2433p2Arr;
            }

            public final Float a(AbstractC2444s1.a aVar, float f11) {
                return Float.valueOf(C2377b2.b(aVar, false, this.f46081b, f11));
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Float invoke(AbstractC2444s1.a aVar, Float f11) {
                return a(aVar, f11.floatValue());
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C2433p2 a(p<? super AbstractC2444s1.a, ? super Float, Float> calculation) {
            return new C2433p2(calculation, null);
        }

        public final C2433p2 b(C2433p2... rulers) {
            return a(new C0658a(rulers));
        }

        public final C2433p2 c(C2433p2... rulers) {
            return a(new b(rulers));
        }

        private Companion() {
        }
    }

    public /* synthetic */ C2433p2(p pVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(pVar);
    }

    @Override // kotlin.AbstractC2373a2
    public float a(float coordinate, InterfaceC2371a0 sourceCoordinates, InterfaceC2371a0 targetCoordinates) {
        return Float.intBitsToFloat((int) (targetCoordinates.Z(sourceCoordinates, e.e((((long) Float.floatToRawIntBits(((int) (sourceCoordinates.b() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(coordinate) << 32))) >> 32));
    }

    private C2433p2(p<? super AbstractC2444s1.a, ? super Float, Float> pVar) {
        super(pVar, null);
    }

    public C2433p2() {
        this(null);
    }
}
