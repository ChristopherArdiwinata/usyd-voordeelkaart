package i2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\f\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\u0013\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Li2/s;", "V", "Li2/p3;", "", "playTimeMillis", "start", "end", "startVelocity", "g", "(Li2/p3;JLi2/s;Li2/s;Li2/s;)Li2/s;", "Li2/s3;", "playTime", "e", "(Li2/s3;J)J", "visibilityThreshold", "", "dampingRatio", "stiffness", "Li2/u;", "f", "(Li2/s;FF)Li2/u;", "", "a", "[I", "EmptyIntArray", "", "b", "[F", "EmptyFloatArray", "Li2/w;", "c", "Li2/w;", "EmptyArcSpline", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f36339a = new int[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float[] f36340b = new float[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w f36341c = new w(new int[2], new float[2], new float[][]{new float[2], new float[2]});

    /* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\n"}, d2 = {"i2/q3$a", "Li2/u;", "", "index", "Li2/l0;", "a", "(I)Li2/l0;", "", "[Li2/l0;", "anims", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final l0[] anims;

        /* JADX WARN: Incorrect types in method signature: (TV;FF)V */
        a(s sVar, float f11, float f12) {
            int size = sVar.getSize();
            l0[] l0VarArr = new l0[size];
            for (int i11 = 0; i11 < size; i11++) {
                l0VarArr[i11] = new l0(f11, f12, sVar.a(i11));
            }
            this.anims = l0VarArr;
        }

        @Override // i2.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l0 get(int index) {
            return this.anims[index];
        }
    }

    /* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"i2/q3$b", "Li2/u;", "", "index", "Li2/l0;", "a", "(I)Li2/l0;", "Li2/l0;", "anim", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final l0 anim;

        b(float f11, float f12) {
            this.anim = new l0(f11, f12, 0.0f, 4, null);
        }

        @Override // i2.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l0 get(int index) {
            return this.anim;
        }
    }

    public static final long e(s3<?> s3Var, long j11) {
        long delayMillis = j11 - ((long) s3Var.getDelayMillis());
        long durationMillis = s3Var.getDurationMillis();
        if (delayMillis < 0) {
            delayMillis = 0;
        }
        return delayMillis > durationMillis ? durationMillis : delayMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <V extends s> u f(V v11, float f11, float f12) {
        return v11 != null ? new a(v11, f11, f12) : new b(f11, f12);
    }

    public static final <V extends s> V g(p3<V> p3Var, long j11, V v11, V v12, V v13) {
        return (V) p3Var.f(j11 * 1000000, v11, v12, v13);
    }
}
