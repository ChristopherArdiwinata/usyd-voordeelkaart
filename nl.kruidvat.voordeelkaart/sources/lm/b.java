package lm;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: LottieAnimatable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J:\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\u000b\u0010\fJ\u0080\u0001\u0010\u0018\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\bH¦@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Llm/b;", "Llm/i;", "Lhm/f;", "composition", "", "progress", "", "iteration", "", "resetLastFrameNanos", "Ll30/j0;", "E", "(Lhm/f;FIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "iterations", "reverseOnRepeat", "speed", "Llm/k;", "clipSpec", "initialProgress", "continueFromPreviousAnimate", "Llm/j;", "cancellationBehavior", "ignoreSystemAnimationsDisabled", "useCompositionFrameRate", "s", "(Lhm/f;IIZFLlm/k;FZLlm/j;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lottie-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b extends i {

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object a(b bVar, hm.f fVar, int i11, int i12, boolean z11, float f11, k kVar, float f12, boolean z12, j jVar, boolean z13, boolean z14, Continuation continuation, int i13, Object obj) {
            boolean z15;
            b bVar2;
            Continuation continuation2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animate");
            }
            int iL = (i13 & 2) != 0 ? bVar.L() : i11;
            int iH = (i13 & 4) != 0 ? bVar.H() : i12;
            boolean zD = (i13 & 8) != 0 ? bVar.D() : z11;
            float fI = (i13 & 16) != 0 ? bVar.I() : f11;
            k kVarS = (i13 & 32) != 0 ? bVar.S() : kVar;
            float fC = (i13 & 64) != 0 ? d.c(fVar, kVarS, fI) : f12;
            boolean z16 = (i13 & 128) != 0 ? false : z12;
            j jVar2 = (i13 & 256) != 0 ? j.Immediately : jVar;
            boolean z17 = (i13 & 512) != 0 ? false : z13;
            if ((i13 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
                z15 = false;
                continuation2 = continuation;
                bVar2 = bVar;
            } else {
                z15 = z14;
                bVar2 = bVar;
                continuation2 = continuation;
            }
            return bVar2.s(fVar, iL, iH, zD, fI, kVarS, fC, z16, jVar2, z17, z15, continuation2);
        }

        public static /* synthetic */ Object b(b bVar, hm.f fVar, float f11, int i11, boolean z11, Continuation continuation, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: snapTo");
            }
            if ((i12 & 1) != 0) {
                fVar = bVar.R();
            }
            if ((i12 & 2) != 0) {
                f11 = bVar.K();
            }
            if ((i12 & 4) != 0) {
                i11 = bVar.L();
            }
            if ((i12 & 8) != 0) {
                z11 = !(f11 == bVar.K());
            }
            return bVar.E(fVar, f11, i11, z11, continuation);
        }
    }

    Object E(hm.f fVar, float f11, int i11, boolean z11, Continuation<? super j0> continuation);

    Object s(hm.f fVar, int i11, int i12, boolean z11, float f11, k kVar, float f12, boolean z12, j jVar, boolean z13, boolean z14, Continuation<? super j0> continuation);
}
