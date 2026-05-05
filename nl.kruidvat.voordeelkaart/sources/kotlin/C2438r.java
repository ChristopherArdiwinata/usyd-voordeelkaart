package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u;
import u4.e;
import z30.p;

/* JADX INFO: renamed from: l5.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ruler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\rB%\b\u0002\u0012\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ'\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0010¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Ll5/r;", "Ll5/a2;", "Lkotlin/Function2;", "Ll5/s1$a;", "", "calculation", "<init>", "(Lz30/p;)V", "()V", "coordinate", "Ll5/a0;", "sourceCoordinates", "targetCoordinates", "a", "(FLl5/a0;Ll5/a0;)F", "b", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2438r extends AbstractC2373a2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l5.r$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Ruler.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Ll5/r$a;", "", "<init>", "()V", "", "Ll5/r;", "rulers", "a", "([Ll5/r;)Ll5/r;", "b", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: l5.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Ruler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll5/s1$a;", "", "defaultValue", "a", "(Ll5/s1$a;F)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class C0659a extends u implements p<AbstractC2444s1.a, Float, Float> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2438r[] f46083b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0659a(C2438r[] c2438rArr) {
                super(2);
                this.f46083b = c2438rArr;
            }

            public final Float a(AbstractC2444s1.a aVar, float f11) {
                return Float.valueOf(C2377b2.b(aVar, true, this.f46083b, f11));
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Float invoke(AbstractC2444s1.a aVar, Float f11) {
                return a(aVar, f11.floatValue());
            }
        }

        /* JADX INFO: renamed from: l5.r$a$b */
        /* JADX INFO: compiled from: Ruler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll5/s1$a;", "", "defaultValue", "a", "(Ll5/s1$a;F)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class b extends u implements p<AbstractC2444s1.a, Float, Float> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2438r[] f46084b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(C2438r[] c2438rArr) {
                super(2);
                this.f46084b = c2438rArr;
            }

            public final Float a(AbstractC2444s1.a aVar, float f11) {
                return Float.valueOf(C2377b2.b(aVar, false, this.f46084b, f11));
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Float invoke(AbstractC2444s1.a aVar, Float f11) {
                return a(aVar, f11.floatValue());
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C2438r a(C2438r... rulers) {
            return new C2438r(new C0659a(rulers), null);
        }

        public final C2438r b(C2438r... rulers) {
            return new C2438r(new b(rulers), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ C2438r(p pVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(pVar);
    }

    @Override // kotlin.AbstractC2373a2
    public float a(float coordinate, InterfaceC2371a0 sourceCoordinates, InterfaceC2371a0 targetCoordinates) {
        return Float.intBitsToFloat((int) (targetCoordinates.Z(sourceCoordinates, e.e((((long) Float.floatToRawIntBits(((int) (sourceCoordinates.b() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(coordinate)) & 4294967295L))) & 4294967295L));
    }

    private C2438r(p<? super AbstractC2444s1.a, ? super Float, Float> pVar) {
        super(pVar, null);
    }

    public C2438r() {
        this(null);
    }
}
