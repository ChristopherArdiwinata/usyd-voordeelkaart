package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC3714y.a;
import kotlin.InterfaceC3666m;
import kotlin.Metadata;
import z30.l;

/* JADX INFO: renamed from: x2.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutIntervalContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0011\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lx2/y;", "Lx2/y$a;", "Interval", "", "<init>", "()V", "", "index", "o", "(I)Ljava/lang/Object;", "l", "Lx2/m;", "m", "()Lx2/m;", "intervals", "n", "()I", "itemCount", "a", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC3714y<Interval extends a> {

    /* JADX INFO: renamed from: x2.y$a */
    /* JADX INFO: compiled from: LazyLayoutIntervalContent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lx2/y$a;", "", "Lkotlin/Function1;", "", "getKey", "()Lz30/l;", "key", "getType", "type", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface a {

        /* JADX INFO: renamed from: x2.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyLayoutIntervalContent.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1268a implements l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C1268a f85612a = new C1268a();

            C1268a() {
            }

            public final Void a(int i11) {
                return null;
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return a(((Number) obj).intValue());
            }
        }

        default l<Integer, Object> getKey() {
            return null;
        }

        default l<Integer, Object> getType() {
            return C1268a.f85612a;
        }
    }

    public final Object l(int index) {
        InterfaceC3666m.a<Interval> aVar = m().get(index);
        return aVar.c().getType().invoke(Integer.valueOf(index - aVar.getStartIndex()));
    }

    public abstract InterfaceC3666m<Interval> m();

    public final int n() {
        return m().a();
    }

    public final Object o(int index) {
        Object objInvoke;
        InterfaceC3666m.a<Interval> aVar = m().get(index);
        int startIndex = index - aVar.getStartIndex();
        l<Integer, Object> key = aVar.c().getKey();
        return (key == null || (objInvoke = key.invoke(Integer.valueOf(startIndex))) == null) ? C3669m2.a(index) : objInvoke;
    }
}
