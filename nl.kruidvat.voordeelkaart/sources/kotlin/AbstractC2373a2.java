package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import z30.p;

/* JADX INFO: renamed from: l5.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ruler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B%\b\u0004\u0012\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH ¢\u0006\u0004\b\f\u0010\rR.\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0011\u0012¨\u0006\u0013"}, d2 = {"Ll5/a2;", "", "Lkotlin/Function2;", "Ll5/s1$a;", "", "calculate", "<init>", "(Lz30/p;)V", "coordinate", "Ll5/a0;", "sourceCoordinates", "targetCoordinates", "a", "(FLl5/a0;Ll5/a0;)F", "Lz30/p;", "b", "()Lz30/p;", "Ll5/r;", "Ll5/p2;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC2373a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p<AbstractC2444s1.a, Float, Float> calculate;

    public /* synthetic */ AbstractC2373a2(p pVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(pVar);
    }

    public abstract float a(float coordinate, InterfaceC2371a0 sourceCoordinates, InterfaceC2371a0 targetCoordinates);

    public final p<AbstractC2444s1.a, Float, Float> b() {
        return this.calculate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private AbstractC2373a2(p<? super AbstractC2444s1.a, ? super Float, Float> pVar) {
        this.calculate = pVar;
    }
}
