package x4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.i3;
import v4.l1;
import v4.q3;

/* JADX INFO: compiled from: CanvasDrawScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx4/d;", "Lx4/h;", "b", "(Lx4/d;)Lx4/h;", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: CanvasDrawScope.kt */
    @Metadata(d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ7\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"x4/b$a", "Lx4/h;", "", "left", "top", "right", "bottom", "Ll30/j0;", "j", "(FFFF)V", "Lv4/q1;", "clipOp", "c", "(FFFFI)V", "Lv4/q3;", "path", "e", "(Lv4/q3;I)V", "d", "(FF)V", "degrees", "Lu4/e;", "pivot", "h", "(FJ)V", "scaleX", "scaleY", "g", "(FFJ)V", "Lv4/k3;", "matrix", "b", "([F)V", "Lu4/k;", "a", "()J", "size", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f85789a;

        a(d dVar) {
            this.f85789a = dVar;
        }

        @Override // x4.h
        public long a() {
            return this.f85789a.a();
        }

        @Override // x4.h
        public void b(float[] matrix) {
            this.f85789a.e().t(matrix);
        }

        @Override // x4.h
        public void c(float left, float top, float right, float bottom, int clipOp) {
            this.f85789a.e().c(left, top, right, bottom, clipOp);
        }

        @Override // x4.h
        public void d(float left, float top) {
            this.f85789a.e().d(left, top);
        }

        @Override // x4.h
        public void e(q3 path, int clipOp) {
            this.f85789a.e().e(path, clipOp);
        }

        @Override // x4.h
        public void g(float scaleX, float scaleY, long pivot) {
            l1 l1VarE = this.f85789a.e();
            int i11 = (int) (pivot >> 32);
            int i12 = (int) (pivot & 4294967295L);
            l1VarE.d(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12));
            l1VarE.f(scaleX, scaleY);
            l1VarE.d(-Float.intBitsToFloat(i11), -Float.intBitsToFloat(i12));
        }

        @Override // x4.h
        public void h(float degrees, long pivot) {
            l1 l1VarE = this.f85789a.e();
            int i11 = (int) (pivot >> 32);
            int i12 = (int) (pivot & 4294967295L);
            l1VarE.d(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12));
            l1VarE.p(degrees);
            l1VarE.d(-Float.intBitsToFloat(i11), -Float.intBitsToFloat(i12));
        }

        @Override // x4.h
        public void j(float left, float top, float right, float bottom) {
            l1 l1VarE = this.f85789a.e();
            d dVar = this.f85789a;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (a() >> 32)) - (right + left);
            long jD = u4.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (a() & 4294967295L)) - (bottom + top))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32));
            if (!(Float.intBitsToFloat((int) (jD >> 32)) >= 0.0f && Float.intBitsToFloat((int) (jD & 4294967295L)) >= 0.0f)) {
                i3.a("Width and height must be greater than or equal to zero");
            }
            dVar.g(jD);
            l1VarE.d(left, top);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h b(d dVar) {
        return new a(dVar);
    }
}
