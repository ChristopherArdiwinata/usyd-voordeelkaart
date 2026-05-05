package o3;

import androidx.compose.runtime.snapshots.g;
import c6.TextFieldValue;
import com.adyen.threeds2.R;
import kotlin.C3886n5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.a7;
import kotlin.coroutines.Continuation;
import kotlin.e4;
import kotlin.g4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.k4;
import kotlin.n3;
import kotlin.w6;
import kotlin.x5;
import kotlin.y5;
import o3.g2;
import u4.e;
import x5.TextLayoutResult;
import x5.a4;
import x5.z3;

/* JADX INFO: compiled from: TextFieldSelectionManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\"\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010\u001e\u001a\u00020\u000fH\u0000¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020,H\u0000¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u00020\b2\b\b\u0002\u00101\u001a\u00020\u000fH\u0000¢\u0006\u0004\b2\u0010\u0012J\u000f\u00103\u001a\u00020\bH\u0000¢\u0006\u0004\b3\u00104J\u001b\u00106\u001a\u00020\b2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\b2\u0006\u00108\u001a\u00020\u0006H\u0000¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\b2\u0006\u00108\u001a\u00020\u0006H\u0000¢\u0006\u0004\b;\u0010:J\u000f\u0010<\u001a\u00020\bH\u0000¢\u0006\u0004\b<\u00104J\u000f\u0010=\u001a\u00020\u000fH\u0000¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\bH\u0080@¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u000fH\u0000¢\u0006\u0004\bA\u0010>J\u000f\u0010B\u001a\u00020\u000fH\u0000¢\u0006\u0004\bB\u0010>J\u000f\u0010C\u001a\u00020\u000fH\u0000¢\u0006\u0004\bC\u0010>J\u000f\u0010D\u001a\u00020\u000fH\u0000¢\u0006\u0004\bD\u0010>J\u001b\u0010F\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010E\u001a\u00020\u000fH\u0000¢\u0006\u0004\bF\u0010GJ\u001b\u0010H\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010E\u001a\u00020\u000fH\u0000¢\u0006\u0004\bH\u0010IJ\u0011\u0010J\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\bJ\u0010\u0015J\u0017\u0010L\u001a\u00020\b2\u0006\u0010K\u001a\u00020(H\u0000¢\u0006\u0004\bL\u0010MJ\u0011\u0010N\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\bN\u0010\u0015J\u0011\u0010O\u001a\u0004\u0018\u00010(H\u0000¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\bH\u0000¢\u0006\u0004\bQ\u00104J\u000f\u0010R\u001a\u00020\bH\u0000¢\u0006\u0004\bR\u00104J\u0017\u0010S\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u000fH\u0000¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020U2\u0006\u0010\u001e\u001a\u00020\u000fH\u0000¢\u0006\u0004\bV\u0010WJ\u0017\u0010Z\u001a\u00020\u001b2\u0006\u0010Y\u001a\u00020XH\u0000¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\bH\u0000¢\u0006\u0004\b\\\u00104J\u000f\u0010]\u001a\u00020\bH\u0000¢\u0006\u0004\b]\u00104J\u000f\u0010^\u001a\u00020\u000fH\u0000¢\u0006\u0004\b^\u0010>R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\"\u0010j\u001a\u00020c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR.\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\b0k8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR$\u0010z\u001a\u0004\u0018\u00010s8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00190{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R)\u0010\u0086\u0001\u001a\u00020\u007f8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R2\u0010\u008e\u0001\u001a\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0087\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R,\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R,\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R,\u0010¦\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R,\u0010®\u0001\u001a\u0005\u0018\u00010§\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R,\u0010¶\u0001\u001a\u0005\u0018\u00010¯\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R,\u0010¾\u0001\u001a\u0005\u0018\u00010·\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R0\u0010Ã\u0001\u001a\u00020\u000f2\u0007\u0010¿\u0001\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bÀ\u0001\u0010}\u001a\u0005\bÁ\u0001\u0010>\"\u0005\bÂ\u0001\u0010\u0012R0\u0010Ç\u0001\u001a\u00020\u000f2\u0007\u0010¿\u0001\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bÄ\u0001\u0010}\u001a\u0005\bÅ\u0001\u0010>\"\u0005\bÆ\u0001\u0010\u0012R\u0018\u0010É\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÈ\u0001\u0010OR\u001b\u0010Ì\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u0018\u0010Î\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÍ\u0001\u0010OR8\u0010Õ\u0001\u001a\u0005\u0018\u00010Ï\u00012\n\u0010¿\u0001\u001a\u0005\u0018\u00010Ï\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÐ\u0001\u0010}\u001a\u0006\bÑ\u0001\u0010Ò\u0001\"\u0006\bÓ\u0001\u0010Ô\u0001R5\u0010Ú\u0001\u001a\u0004\u0018\u00010\u001b2\t\u0010¿\u0001\u001a\u0004\u0018\u00010\u001b8F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\bÖ\u0001\u0010}\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0005\bÙ\u0001\u00107R\u0019\u0010Ý\u0001\u001a\u00030Û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÜ\u0001\u0010NR\u0018\u0010ß\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bR\u0010Þ\u0001R\u001b\u0010â\u0001\u001a\u0005\u0018\u00010à\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bD\u0010á\u0001R)\u0010æ\u0001\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b=\u0010Ë\u0001\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0005\bå\u0001\u0010\nR/\u0010é\u0001\u001a\u00020\u000f2\u0007\u0010¿\u0001\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0014\n\u0004\bB\u0010}\u001a\u0005\bç\u0001\u0010>\"\u0005\bè\u0001\u0010\u0012R0\u0010ñ\u0001\u001a\u00030ê\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001e\n\u0005\bA\u0010ë\u0001\u0012\u0005\bð\u0001\u00104\u001a\u0006\bì\u0001\u0010í\u0001\"\u0006\bî\u0001\u0010ï\u0001R\u001d\u0010ô\u0001\u001a\u00020,8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\bC\u0010ò\u0001\u001a\u0005\bó\u0001\u00100R\u001f\u0010ù\u0001\u001a\u00030õ\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b<\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001R&\u0010ü\u0001\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bF\u0010º\u0001\u001a\u0005\bú\u0001\u0010>\"\u0005\bû\u0001\u0010\u0012R\u0016\u0010þ\u0001\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bý\u0001\u0010>R\u0016\u0010\u0080\u0002\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÿ\u0001\u0010>R(\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002\"\u0006\b\u0083\u0002\u0010\u0084\u0002R\u0018\u0010\u0086\u0002\u001a\u0004\u0018\u00010(8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0002\u0010PR\u0015\u0010\u008a\u0002\u001a\u00030\u0087\u00028F¢\u0006\b\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002R\u001d\u0010\u008d\u0002\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u000e\u0012\u0005\b\u008c\u0002\u00104\u001a\u0005\b\u008b\u0002\u0010>¨\u0006\u008e\u0002"}, d2 = {"Lo3/g2;", "", "Lc3/w6;", "undoManager", "<init>", "(Lc3/w6;)V", "Lx5/z3;", "selection", "Ll30/j0;", "u0", "(Lx5/z3;)V", "Ll30/s;", "", m20.a.f49005b, "()Ll30/s;", "", "show", "Y0", "(Z)V", "Lf70/b2;", "W0", "()Lf70/b2;", "Lu4/g;", "Q", "()Lu4/g;", "Lc6/t0;", "value", "Lu4/e;", "currentPosition", "isStartOfSelection", "isStartHandle", "Lo3/r0;", "adjustment", "isTouchBasedSelection", "Z0", "(Lc6/t0;JZZLo3/r0;Z)J", "Lc3/t2;", "handleState", "H0", "(Lc3/t2;)V", "Lx5/e;", "annotatedString", "G", "(Lx5/e;J)Lc6/t0;", "Lc3/g4;", "q0", "(Z)Lc3/g4;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Lc3/g4;", "showFloatingToolbar", "M", "O", "()V", "position", "K", "(Lu4/e;)V", "range", "P0", "(J)V", "C0", "B", "x", "()Z", "X0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "y", "A", "w", "cancelSelection", "C", "(Z)Lf70/b2;", "E", "(Z)Lx5/e;", "w0", "text", "x0", "(Lx5/e;)V", "I", "J", "()Lx5/e;", "y0", "v", "b0", "(Z)J", "", "a0", "(Z)F", "Ll6/e;", "density", "V", "(Ll6/e;)J", "V0", "r0", "t0", "a", "Lc3/w6;", "getUndoManager", "()Lc3/w6;", "Lc6/i0;", "b", "Lc6/i0;", "h0", "()Lc6/i0;", "L0", "(Lc6/i0;)V", "offsetMapping", "Lkotlin/Function1;", "c", "Lz30/l;", "i0", "()Lz30/l;", "M0", "(Lz30/l;)V", "onValueChange", "Lc3/n3;", "d", "Lc3/n3;", "k0", "()Lc3/n3;", "Q0", "(Lc3/n3;)V", "state", "Lz3/i2;", "e", "Lz3/i2;", "valueState", "Lc6/e1;", "f", "Lc6/e1;", "getVisualTransformation$foundation", "()Lc6/e1;", "U0", "(Lc6/e1;)V", "visualTransformation", "Lkotlin/Function0;", "g", "Lz30/a;", "getRequestAutofillAction$foundation", "()Lz30/a;", "O0", "(Lz30/a;)V", "requestAutofillAction", "Landroidx/compose/ui/platform/z0;", "h", "Landroidx/compose/ui/platform/z0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()Landroidx/compose/ui/platform/z0;", "z0", "(Landroidx/compose/ui/platform/z0;)V", "clipboard", "Lf70/o0;", "i", "Lf70/o0;", "T", "()Lf70/o0;", "A0", "(Lf70/o0;)V", "coroutineScope", "Lo3/w;", "j", "Lo3/w;", "j0", "()Lo3/w;", "N0", "(Lo3/w;)V", "platformSelectionBehaviors", "Landroidx/compose/ui/platform/z2;", "k", "Landroidx/compose/ui/platform/z2;", "l0", "()Landroidx/compose/ui/platform/z2;", "R0", "(Landroidx/compose/ui/platform/z2;)V", "textToolbar", "Lc5/a;", "l", "Lc5/a;", "c0", "()Lc5/a;", "I0", "(Lc5/a;)V", "hapticFeedBack", "Lt4/d0;", "m", "Lt4/d0;", "Z", "()Lt4/d0;", "G0", "(Lt4/d0;)V", "focusRequester", "<set-?>", "n", "X", "E0", "editable", "o", "Y", "F0", "enabled", "p", "dragBeginPosition", "q", "Lx5/z3;", "dragBeginSelection", "r", "dragTotalDistance", "Lc3/s2;", "s", "W", "()Lc3/s2;", "D0", "(Lc3/s2;)V", "draggingHandle", "t", "U", "()Lu4/e;", "B0", "currentDragPosition", "", "u", "previousRawDragOffset", "Lc6/t0;", "oldValue", "Lo3/g1;", "Lo3/g1;", "previousSelectionLayout", "f0", "()Lx5/z3;", "K0", "latestSelection", "d0", "J0", "hasAvailableTextToPaste", "Li3/s;", "Li3/s;", "getToolbarRequester$foundation", "()Li3/s;", "setToolbarRequester$foundation", "(Li3/s;)V", "getToolbarRequester$foundation$annotations", "toolbarRequester", "Lc3/g4;", "n0", "touchSelectionObserver", "Lo3/t;", "Lo3/t;", "g0", "()Lo3/t;", "mouseSelectionObserver", "getTextToolbarShownViaProvider$foundation", "S0", "textToolbarShownViaProvider", "s0", "isPassword", "e0", "hasSelection", "p0", "()Lc6/t0;", "T0", "(Lc6/t0;)V", "o0", "transformedText", "Lo4/m;", "R", "()Lo4/m;", "contextMenuAreaModifier", "m0", "getTextToolbarShown$foundation$annotations", "textToolbarShown", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g2 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final g4 touchSelectionObserver;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final t mouseSelectionObserver;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean textToolbarShownViaProvider;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final w6 undoManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private c6.i0 offsetMapping;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super TextFieldValue, l30.j0> onValueChange;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private n3 state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<TextFieldValue> valueState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private c6.e1 visualTransformation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private z30.a<l30.j0> requestAutofillAction;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private androidx.compose.ui.platform.z0 clipboard;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private f70.o0 coroutineScope;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private w platformSelectionBehaviors;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private androidx.compose.ui.platform.z2 textToolbar;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private c5.a hapticFeedBack;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private t4.d0 focusRequester;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 editable;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 enabled;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long dragBeginPosition;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private z3 dragBeginSelection;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long dragTotalDistance;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 draggingHandle;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 currentDragPosition;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int previousRawDragOffset;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private TextFieldValue oldValue;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private g1 previousSelectionLayout;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private z3 latestSelection;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 hasAvailableTextToPaste;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private i3.s toolbarRequester;

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$1", f = "TextFieldSelectionManager.kt", l = {228, 230}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu4/e;", "clickLocation", "Ll30/j0;", "<anonymous>", "(Lu4/e;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<u4.e, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ long f55773b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Object c(long j11, Continuation<? super l30.j0> continuation) {
            return ((a) create(u4.e.d(j11), continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = g2.this.new a(continuation);
            aVar.f55773b = ((u4.e) obj).getPackedValue();
            return aVar;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(u4.e eVar, Continuation<? super l30.j0> continuation) {
            return c(eVar.getPackedValue(), continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
        
            if (r6.b(r7, r8, r10, r12) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r12.f55772a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r13)
                goto L62
            L12:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L1a:
                long r3 = r12.f55773b
                l30.v.b(r13)
                goto L33
            L20:
                l30.v.b(r13)
                long r4 = r12.f55773b
                o3.g2 r13 = o3.g2.this
                r12.f55773b = r4
                r12.f55772a = r3
                java.lang.Object r13 = r13.X0(r12)
                if (r13 != r0) goto L32
                goto L61
            L32:
                r3 = r4
            L33:
                o3.g2 r13 = o3.g2.this
                l30.s r13 = o3.g2.f(r13)
                if (r13 == 0) goto L62
                o3.g2 r1 = o3.g2.this
                java.lang.Object r5 = r13.a()
                r7 = r5
                java.lang.String r7 = (java.lang.String) r7
                java.lang.Object r13 = r13.b()
                x5.z3 r13 = (x5.z3) r13
                long r8 = r13.getPackedValue()
                o3.w r6 = r1.getPlatformSelectionBehaviors()
                if (r6 == 0) goto L62
                u4.e r10 = u4.e.d(r3)
                r12.f55772a = r2
                r11 = r12
                java.lang.Object r13 = r6.b(r7, r8, r10, r11)
                if (r13 != r0) goto L62
            L61:
                return r0
            L62:
                l30.j0 r13 = l30.j0.f45804a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: o3.g2.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$2", f = "TextFieldSelectionManager.kt", l = {241, 243}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55775a;

        b(Continuation<? super b> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return g2.this.new b(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
        
            if (r8.a(r4, r5, r7) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r7.f55775a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r8)
                goto L55
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                l30.v.b(r8)
                goto L2c
            L1e:
                l30.v.b(r8)
                o3.g2 r8 = o3.g2.this
                r7.f55775a = r3
                java.lang.Object r8 = r8.X0(r7)
                if (r8 != r0) goto L2c
                goto L54
            L2c:
                o3.g2 r8 = o3.g2.this
                l30.s r8 = o3.g2.f(r8)
                if (r8 == 0) goto L55
                o3.g2 r1 = o3.g2.this
                java.lang.Object r4 = r8.a()
                java.lang.String r4 = (java.lang.String) r4
                java.lang.Object r8 = r8.b()
                x5.z3 r8 = (x5.z3) r8
                long r5 = r8.getPackedValue()
                o3.w r8 = r1.getPlatformSelectionBehaviors()
                if (r8 == 0) goto L55
                r7.f55775a = r2
                java.lang.Object r8 = r8.a(r4, r5, r7)
                if (r8 != r0) goto L55
            L54:
                return r0
            L55:
                o3.g2 r8 = o3.g2.this
                r8.S0(r3)
                l30.j0 r8 = l30.j0.f45804a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: o3.g2.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((b) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$3", f = "TextFieldSelectionManager.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55777a;

        c(Continuation<? super c> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return g2.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f55777a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            g2.this.S0(false);
            return l30.j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((c) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$copy$1", f = "TextFieldSelectionManager.kt", l = {886}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55779a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f55781c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z11, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f55781c = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g2.this.new d(this.f55781c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f55779a;
            if (i11 == 0) {
                l30.v.b(obj);
                x5.e eVarE = g2.this.E(this.f55781c);
                if (eVarE == null) {
                    return l30.j0.f45804a;
                }
                androidx.compose.ui.platform.z0 clipboard = g2.this.getClipboard();
                if (clipboard != null) {
                    androidx.compose.ui.platform.y0 y0VarF = s2.b.f(eVarE);
                    this.f55779a = 1;
                    if (clipboard.b(y0VarF, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$cut$1", f = "TextFieldSelectionManager.kt", l = {966}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55783a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g2.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f55783a;
            if (i11 == 0) {
                l30.v.b(obj);
                x5.e eVarJ = g2.this.J();
                if (eVarJ == null) {
                    return l30.j0.f45804a;
                }
                androidx.compose.ui.platform.z0 clipboard = g2.this.getClipboard();
                if (clipboard != null) {
                    androidx.compose.ui.platform.y0 y0VarF = s2.b.f(eVarJ);
                    this.f55783a = 1;
                    if (clipboard.b(y0VarF, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$maybeSuggestSelection$1", f = "TextFieldSelectionManager.kt", l = {567}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w f55788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f55789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f55790d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z3 f55791e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ g2 f55792f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ c6.i0 f55793g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(w wVar, String str, long j11, z3 z3Var, g2 g2Var, c6.i0 i0Var, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f55788b = wVar;
            this.f55789c = str;
            this.f55790d = j11;
            this.f55791e = z3Var;
            this.f55792f = g2Var;
            this.f55793g = i0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new h(this.f55788b, this.f55789c, this.f55790d, this.f55791e, this.f55792f, this.f55793g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f55787a;
            if (i11 == 0) {
                l30.v.b(obj);
                w wVar = this.f55788b;
                String str = this.f55789c;
                long j11 = this.f55790d;
                this.f55787a = 1;
                obj = wVar.c(str, j11, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            z3 z3Var = (z3) obj;
            if (z3Var == null) {
                return l30.j0.f45804a;
            }
            c6.i0 i0Var = this.f55793g;
            long packedValue = z3Var.getPackedValue();
            long jB = a4.b(i0Var.a(z3.n(packedValue)), i0Var.a(z3.i(packedValue)));
            if (!z3.f(jB, this.f55791e) && kotlin.jvm.internal.s.e(this.f55792f.p0().l(), this.f55789c) && this.f55793g == this.f55792f.getOffsetMapping()) {
                z30.l<TextFieldValue, l30.j0> lVarI0 = this.f55792f.i0();
                g2 g2Var = this.f55792f;
                lVarI0.invoke(g2Var.G(g2Var.p0().getText(), jB));
                this.f55792f.K0(z3.b(jB));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010%\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"o3/g2$i", "Lo3/t;", "Lu4/e;", "downPosition", "", "e", "(J)Z", "dragPosition", "d", "Lo3/r0;", "adjustment", "", "clickCount", "c", "(JLo3/r0;I)Z", "a", "(JLo3/r0;)Z", "Lc6/t0;", "value", "currentPosition", "isStartOfSelection", "Lx5/z3;", "f", "(Lc6/t0;JZLo3/r0;)J", "Ll30/j0;", "b", "()V", "Z", "isDoubleOrTripleClickSelectionOnly", "()Z", "setDoubleOrTripleClickSelectionOnly", "(Z)V", "Lx5/z3;", "getInitialSelection", "()Lx5/z3;", "setInitialSelection", "(Lx5/z3;)V", "initialSelection", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean isDoubleOrTripleClickSelectionOnly = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private z3 initialSelection;

        i() {
        }

        @Override // o3.t
        public boolean a(long dragPosition, r0 adjustment) {
            n3 state;
            if (!g2.this.Y() || g2.this.p0().l().length() == 0 || (state = g2.this.getState()) == null || state.n() == null) {
                return false;
            }
            f(g2.this.p0(), dragPosition, false, adjustment);
            return true;
        }

        @Override // o3.t
        public void b() {
            if (this.isDoubleOrTripleClickSelectionOnly) {
                g2.this.u0(this.initialSelection);
            }
        }

        @Override // o3.t
        public boolean c(long downPosition, r0 adjustment, int clickCount) {
            n3 state;
            if (!g2.this.Y() || g2.this.p0().l().length() == 0 || (state = g2.this.getState()) == null || state.n() == null) {
                return false;
            }
            t4.d0 focusRequester = g2.this.getFocusRequester();
            if (focusRequester != null) {
                t4.d0.g(focusRequester, 0, 1, null);
            }
            g2.this.dragBeginPosition = downPosition;
            g2.this.previousRawDragOffset = -1;
            g2.N(g2.this, false, 1, null);
            long jF = f(g2.this.p0(), g2.this.dragBeginPosition, true, adjustment);
            if (clickCount >= 2) {
                this.isDoubleOrTripleClickSelectionOnly = true;
                this.initialSelection = z3.b(jF);
            }
            return true;
        }

        @Override // o3.t
        public boolean d(long dragPosition) {
            n3 state;
            if (!g2.this.Y() || g2.this.p0().l().length() == 0 || (state = g2.this.getState()) == null || state.n() == null) {
                return false;
            }
            f(g2.this.p0(), dragPosition, false, r0.INSTANCE.l());
            return true;
        }

        @Override // o3.t
        public boolean e(long downPosition) {
            n3 state = g2.this.getState();
            if (state == null || state.n() == null || !g2.this.Y()) {
                return false;
            }
            g2.this.previousRawDragOffset = -1;
            t4.d0 focusRequester = g2.this.getFocusRequester();
            if (focusRequester != null) {
                t4.d0.g(focusRequester, 0, 1, null);
            }
            f(g2.this.p0(), downPosition, false, r0.INSTANCE.l());
            return true;
        }

        public final long f(TextFieldValue value, long currentPosition, boolean isStartOfSelection, r0 adjustment) {
            long jZ0 = g2.this.Z0(value, currentPosition, isStartOfSelection, false, adjustment, false);
            if (!z3.f(jZ0, this.initialSelection)) {
                this.isDoubleOrTripleClickSelectionOnly = false;
            }
            g2.this.H0(z3.h(jZ0) ? kotlin.t2.Cursor : kotlin.t2.Selection);
            return jZ0;
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$paste$1", f = "TextFieldSelectionManager.kt", l = {923, 923}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55797a;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g2.this.new j(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
        
            if (r5 == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r4.f55797a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r5)
                goto L3f
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                l30.v.b(r5)
                goto L32
            L1e:
                l30.v.b(r5)
                o3.g2 r5 = o3.g2.this
                androidx.compose.ui.platform.z0 r5 = r5.getClipboard()
                if (r5 == 0) goto L4c
                r4.f55797a = r3
                java.lang.Object r5 = r5.a(r4)
                if (r5 != r0) goto L32
                goto L3e
            L32:
                androidx.compose.ui.platform.y0 r5 = (androidx.compose.ui.platform.y0) r5
                if (r5 == 0) goto L4c
                r4.f55797a = r2
                java.lang.Object r5 = s2.b.e(r5, r4)
                if (r5 != r0) goto L3f
            L3e:
                return r0
            L3f:
                x5.e r5 = (x5.e) r5
                if (r5 != 0) goto L44
                goto L4c
            L44:
                o3.g2 r0 = o3.g2.this
                r0.x0(r5)
                l30.j0 r5 = l30.j0.f45804a
                return r5
            L4c:
                l30.j0 r5 = l30.j0.f45804a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: o3.g2.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1", f = "TextFieldSelectionManager.kt", l = {1078}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55799a;

        /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1$1$copy$1$1", f = "TextFieldSelectionManager.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f55801a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g2 f55802b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g2 g2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f55802b = g2Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f55802b, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f55801a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                g2.D(this.f55802b, false, 1, null);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1$1$cut$1$1", f = "TextFieldSelectionManager.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f55803a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g2 f55804b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(g2 g2Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f55804b = g2Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f55804b, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f55803a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                this.f55804b.I();
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1$1$paste$1$1", f = "TextFieldSelectionManager.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f55805a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g2 f55806b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(g2 g2Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f55806b = g2Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new c(this.f55806b, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f55805a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                this.f55806b.w0();
                return l30.j0.f45804a;
            }
        }

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 p(g2 g2Var) {
            f70.o0 coroutineScope = g2Var.getCoroutineScope();
            if (coroutineScope != null) {
                f70.k.d(coroutineScope, null, f70.q0.UNDISPATCHED, new a(g2Var, null), 1, null);
            }
            g2Var.r0();
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 q(g2 g2Var) {
            f70.o0 coroutineScope = g2Var.getCoroutineScope();
            if (coroutineScope != null) {
                f70.k.d(coroutineScope, null, f70.q0.UNDISPATCHED, new b(g2Var, null), 1, null);
            }
            g2Var.r0();
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 r(g2 g2Var) {
            f70.o0 coroutineScope = g2Var.getCoroutineScope();
            if (coroutineScope != null) {
                f70.k.d(coroutineScope, null, f70.q0.UNDISPATCHED, new c(g2Var, null), 1, null);
            }
            g2Var.r0();
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 t(g2 g2Var) {
            g2Var.y0();
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 u(g2 g2Var) {
            g2Var.v();
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g2.this.new k(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f55799a;
            if (i11 == 0) {
                l30.v.b(obj);
                g2 g2Var = g2.this;
                this.f55799a = 1;
                if (g2Var.X0(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            final g2 g2Var2 = g2.this;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            z30.l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                z30.a<l30.j0> aVar = g2Var2.x() ? new z30.a() { // from class: o3.h2
                    @Override // z30.a
                    public final Object invoke() {
                        return g2.k.p(g2Var2);
                    }
                } : null;
                z30.a<l30.j0> aVar2 = g2Var2.y() ? new z30.a() { // from class: o3.i2
                    @Override // z30.a
                    public final Object invoke() {
                        return g2.k.q(g2Var2);
                    }
                } : null;
                z30.a<l30.j0> aVar3 = g2Var2.z() ? new z30.a() { // from class: o3.j2
                    @Override // z30.a
                    public final Object invoke() {
                        return g2.k.r(g2Var2);
                    }
                } : null;
                z30.a<l30.j0> aVar4 = g2Var2.A() ? new z30.a() { // from class: o3.k2
                    @Override // z30.a
                    public final Object invoke() {
                        return g2.k.t(g2Var2);
                    }
                } : null;
                z30.a<l30.j0> aVar5 = g2Var2.w() ? new z30.a() { // from class: o3.l2
                    @Override // z30.a
                    public final Object invoke() {
                        return g2.k.u(g2Var2);
                    }
                } : null;
                androidx.compose.ui.platform.z2 textToolbar = g2Var2.getTextToolbar();
                if (textToolbar != null) {
                    textToolbar.b(g2Var2.Q(), aVar, aVar3, aVar2, aVar4, aVar5);
                }
                l30.j0 j0Var = l30.j0.f45804a;
                companion.l(gVarD, gVarE, lVarG);
                return l30.j0.f45804a;
            } catch (Throwable th2) {
                companion.l(gVarD, gVarE, lVarG);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager", f = "TextFieldSelectionManager.kt", l = {822}, m = "updateClipboardEntry$foundation", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class m extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f55811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f55812b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f55814d;

        m(Continuation<? super m> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f55812b = obj;
            this.f55814d |= Integer.MIN_VALUE;
            return g2.this.X0(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B0(u4.e eVar) {
        this.currentDragPosition.setValue(eVar);
    }

    public static /* synthetic */ f70.b2 D(g2 g2Var, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return g2Var.C(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D0(kotlin.s2 s2Var) {
        this.draggingHandle.setValue(s2Var);
    }

    public static /* synthetic */ x5.e F(g2 g2Var, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return g2Var.E(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextFieldValue G(x5.e annotatedString, long selection) {
        return new TextFieldValue(annotatedString, selection, (z3) null, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H0(kotlin.t2 handleState) {
        n3 n3Var = this.state;
        if (n3Var != null) {
            if (n3Var.g() == handleState) {
                n3Var = null;
            }
            if (n3Var != null) {
                n3Var.K(handleState);
            }
        }
    }

    private final void J0(boolean z11) {
        this.hasAvailableTextToPaste.setValue(Boolean.valueOf(z11));
    }

    public static /* synthetic */ void L(g2 g2Var, u4.e eVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            eVar = null;
        }
        g2Var.K(eVar);
    }

    public static /* synthetic */ void N(g2 g2Var, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        g2Var.M(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u4.g Q() {
        char c11;
        long j11;
        float fIntBitsToFloat;
        InterfaceC2371a0 interfaceC2371a0M;
        TextLayoutResult value;
        u4.g gVarE;
        InterfaceC2371a0 interfaceC2371a0M2;
        TextLayoutResult value2;
        u4.g gVarE2;
        InterfaceC2371a0 interfaceC2371a0M3;
        InterfaceC2371a0 interfaceC2371a0M4;
        n3 n3Var = this.state;
        if (n3Var != null) {
            if (n3Var.getIsLayoutResultStale()) {
                n3Var = null;
            }
            if (n3Var != null) {
                int iB = this.offsetMapping.b(z3.n(p0().getSelection()));
                int iB2 = this.offsetMapping.b(z3.i(p0().getSelection()));
                n3 n3Var2 = this.state;
                long jC = (n3Var2 == null || (interfaceC2371a0M4 = n3Var2.m()) == null) ? u4.e.INSTANCE.c() : interfaceC2371a0M4.u0(b0(true));
                n3 n3Var3 = this.state;
                long jC2 = (n3Var3 == null || (interfaceC2371a0M3 = n3Var3.m()) == null) ? u4.e.INSTANCE.c() : interfaceC2371a0M3.u0(b0(false));
                n3 n3Var4 = this.state;
                float fIntBitsToFloat2 = 0.0f;
                if (n3Var4 == null || (interfaceC2371a0M2 = n3Var4.m()) == null) {
                    c11 = ' ';
                    j11 = 4294967295L;
                    fIntBitsToFloat = 0.0f;
                } else {
                    y5 y5VarN = n3Var.n();
                    c11 = ' ';
                    j11 = 4294967295L;
                    fIntBitsToFloat = Float.intBitsToFloat((int) (interfaceC2371a0M2.u0(u4.e.e((((long) Float.floatToRawIntBits((y5VarN == null || (value2 = y5VarN.getValue()) == null || (gVarE2 = value2.e(iB)) == null) ? 0.0f : gVarE2.getTop())) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32))) & 4294967295L));
                }
                n3 n3Var5 = this.state;
                if (n3Var5 != null && (interfaceC2371a0M = n3Var5.m()) != null) {
                    y5 y5VarN2 = n3Var.n();
                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (interfaceC2371a0M.u0(u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << c11) | (((long) Float.floatToRawIntBits((y5VarN2 == null || (value = y5VarN2.getValue()) == null || (gVarE = value.e(iB2)) == null) ? 0.0f : gVarE.getTop())) & j11))) & j11));
                }
                int i11 = (int) (jC >> c11);
                int i12 = (int) (jC2 >> c11);
                return new u4.g(Math.min(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12)), Math.max(Float.intBitsToFloat((int) (jC & j11)), Float.intBitsToFloat((int) (jC2 & j11))) + (l6.i.j(25) * n3Var.getTextDelegate().getDensity().getDensity()));
            }
        }
        return u4.g.INSTANCE.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l30.s<String, z3> S() {
        String text;
        z3 z3Var;
        x5.e eVarO0 = o0();
        if (eVarO0 == null || (text = eVarO0.getText()) == null || (z3Var = this.latestSelection) == null) {
            return null;
        }
        long packedValue = z3Var.getPackedValue();
        return new l30.s<>(text, z3.b(a4.b(this.offsetMapping.b(z3.n(packedValue)), this.offsetMapping.b(z3.i(packedValue)))));
    }

    private final f70.b2 W0() {
        f70.o0 o0Var = this.coroutineScope;
        if (o0Var != null) {
            return f70.k.d(o0Var, null, f70.q0.UNDISPATCHED, new k(null), 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y0(boolean show) {
        n3 n3Var = this.state;
        if (n3Var != null) {
            n3Var.U(show);
        }
        if (show) {
            V0();
        } else {
            r0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long Z0(TextFieldValue value, long currentPosition, boolean isStartOfSelection, boolean isStartHandle, r0 adjustment, boolean isTouchBasedSelection) {
        y5 y5VarN;
        int i11;
        c5.a aVar;
        n3 n3Var = this.state;
        if (n3Var == null || (y5VarN = n3Var.n()) == null) {
            return z3.INSTANCE.a();
        }
        long jB = a4.b(this.offsetMapping.b(z3.n(value.getSelection())), this.offsetMapping.b(z3.i(value.getSelection())));
        boolean z11 = false;
        int iD = y5VarN.d(currentPosition, false);
        int iN = (isStartHandle || isStartOfSelection) ? iD : z3.n(jB);
        int i12 = (!isStartHandle || isStartOfSelection) ? iD : z3.i(jB);
        g1 g1Var = this.previousSelectionLayout;
        if (isStartOfSelection || g1Var == null || (i11 = this.previousRawDragOffset) == -1) {
            i11 = -1;
        }
        g1 g1VarB = i1.b(y5VarN.getValue(), iN, i12, i11, jB, isStartOfSelection, isStartHandle);
        if (!g1VarB.g(g1Var)) {
            return value.getSelection();
        }
        this.previousSelectionLayout = g1VarB;
        this.previousRawDragOffset = iD;
        Selection selectionA = adjustment.a(g1VarB);
        long jB2 = a4.b(this.offsetMapping.a(selectionA.getStart().getOffset()), this.offsetMapping.a(selectionA.getEnd().getOffset()));
        if (z3.g(jB2, value.getSelection())) {
            return value.getSelection();
        }
        boolean z12 = z3.m(jB2) != z3.m(value.getSelection()) && z3.g(a4.b(z3.i(jB2), z3.n(jB2)), value.getSelection());
        boolean z13 = z3.h(jB2) && z3.h(value.getSelection());
        if (isTouchBasedSelection && value.l().length() > 0 && !z12 && !z13 && (aVar = this.hapticFeedBack) != null) {
            aVar.a(c5.b.INSTANCE.j());
        }
        this.onValueChange.invoke(G(value.getText(), jB2));
        this.latestSelection = z3.b(jB2);
        if (!isTouchBasedSelection) {
            Y0(!z3.h(jB2));
        }
        n3 n3Var2 = this.state;
        if (n3Var2 != null) {
            n3Var2.M(isTouchBasedSelection);
        }
        n3 n3Var3 = this.state;
        if (n3Var3 != null) {
            n3Var3.W(!z3.h(jB2) && g3.y(this, true));
        }
        n3 n3Var4 = this.state;
        if (n3Var4 != null) {
            n3Var4.V(!z3.h(jB2) && g3.y(this, false));
        }
        n3 n3Var5 = this.state;
        if (n3Var5 != null) {
            if (z3.h(jB2) && g3.y(this, true)) {
                z11 = true;
            }
            n3Var5.T(z11);
        }
        return jB2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.g c(g2 g2Var, InterfaceC2371a0 interfaceC2371a0) {
        InterfaceC2371a0 interfaceC2371a0M;
        u4.g gVarQ = g2Var.Q();
        n3 n3Var = g2Var.state;
        if (n3Var == null || (interfaceC2371a0M = n3Var.m()) == null) {
            return null;
        }
        return i3.o.b(gVarQ, interfaceC2371a0M, interfaceC2371a0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean d0() {
        return ((Boolean) this.hasAvailableTextToPaste.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e0() {
        return !z3.h(p0().getSelection());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s0() {
        return this.visualTransformation instanceof c6.k0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u0(z3 selection) {
        w wVar;
        x5.e eVarO0;
        String text;
        f70.o0 o0Var;
        if (selection == null || (wVar = this.platformSelectionBehaviors) == null || (eVarO0 = o0()) == null || (text = eVarO0.getText()) == null) {
            return;
        }
        c6.i0 i0Var = this.offsetMapping;
        long jB = a4.b(i0Var.b(z3.n(selection.getPackedValue())), i0Var.b(z3.i(selection.getPackedValue())));
        if (text.length() <= 0 || z3.h(jB) || (o0Var = this.coroutineScope) == null) {
            return;
        }
        f70.k.d(o0Var, null, null, new h(wVar, text, jB, selection, this, i0Var, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v0(TextFieldValue textFieldValue) {
        return l30.j0.f45804a;
    }

    public final boolean A() {
        return z3.j(p0().getSelection()) != p0().l().length();
    }

    public final void A0(f70.o0 o0Var) {
        this.coroutineScope = o0Var;
    }

    public final void B() {
        n3 n3Var = this.state;
        if (n3Var != null) {
            n3Var.J(z3.INSTANCE.a());
        }
        n3 n3Var2 = this.state;
        if (n3Var2 != null) {
            n3Var2.S(z3.INSTANCE.a());
        }
    }

    public final f70.b2 C(boolean cancelSelection) {
        f70.o0 o0Var = this.coroutineScope;
        if (o0Var != null) {
            return f70.k.d(o0Var, null, f70.q0.UNDISPATCHED, new d(cancelSelection, null), 1, null);
        }
        return null;
    }

    public final void C0(long range) {
        n3 n3Var = this.state;
        if (n3Var != null) {
            n3Var.J(range);
        }
        n3 n3Var2 = this.state;
        if (n3Var2 != null) {
            n3Var2.S(z3.INSTANCE.a());
        }
        if (z3.h(range)) {
            return;
        }
        O();
    }

    public final x5.e E(boolean cancelSelection) {
        if (!e0() || s0()) {
            return null;
        }
        x5.e eVarA = c6.u0.a(p0());
        if (!cancelSelection) {
            return eVarA;
        }
        int iK = z3.k(p0().getSelection());
        this.onValueChange.invoke(G(p0().getText(), a4.b(iK, iK)));
        H0(kotlin.t2.None);
        return eVarA;
    }

    public final void E0(boolean z11) {
        this.editable.setValue(Boolean.valueOf(z11));
    }

    public final void F0(boolean z11) {
        this.enabled.setValue(Boolean.valueOf(z11));
    }

    public final void G0(t4.d0 d0Var) {
        this.focusRequester = d0Var;
    }

    public final g4 H() {
        return new e();
    }

    public final f70.b2 I() {
        f70.o0 o0Var = this.coroutineScope;
        if (o0Var != null) {
            return f70.k.d(o0Var, null, f70.q0.UNDISPATCHED, new f(null), 1, null);
        }
        return null;
    }

    public final void I0(c5.a aVar) {
        this.hapticFeedBack = aVar;
    }

    public final x5.e J() {
        if (!e0() || !X() || s0()) {
            return null;
        }
        x5.e eVarA = c6.u0.a(p0());
        x5.e eVarQ = c6.u0.c(p0(), p0().l().length()).q(c6.u0.b(p0(), p0().l().length()));
        int iL = z3.l(p0().getSelection());
        this.onValueChange.invoke(G(eVarQ, a4.b(iL, iL)));
        H0(kotlin.t2.None);
        w6 w6Var = this.undoManager;
        if (w6Var != null) {
            w6Var.a();
        }
        return eVarA;
    }

    public final void K(u4.e position) {
        if (!z3.h(p0().getSelection())) {
            n3 n3Var = this.state;
            y5 y5VarN = n3Var != null ? n3Var.n() : null;
            TextFieldValue textFieldValueH = TextFieldValue.h(p0(), null, a4.a((position == null || y5VarN == null) ? z3.k(p0().getSelection()) : this.offsetMapping.a(y5.e(y5VarN, position.getPackedValue(), false, 2, null))), null, 5, null);
            this.onValueChange.invoke(textFieldValueH);
            this.latestSelection = z3.b(textFieldValueH.getSelection());
        }
        H0((position == null || p0().l().length() <= 0) ? kotlin.t2.None : kotlin.t2.Cursor);
        Y0(false);
    }

    public final void K0(z3 z3Var) {
        this.latestSelection = z3Var;
    }

    public final void L0(c6.i0 i0Var) {
        this.offsetMapping = i0Var;
    }

    public final void M(boolean showFloatingToolbar) {
        t4.d0 d0Var;
        n3 n3Var = this.state;
        if (n3Var != null && !n3Var.h() && (d0Var = this.focusRequester) != null) {
            t4.d0.g(d0Var, 0, 1, null);
        }
        this.oldValue = p0();
        Y0(showFloatingToolbar);
        H0(kotlin.t2.Selection);
    }

    public final void M0(z30.l<? super TextFieldValue, l30.j0> lVar) {
        this.onValueChange = lVar;
    }

    public final void N0(w wVar) {
        this.platformSelectionBehaviors = wVar;
    }

    public final void O() {
        Y0(false);
        H0(kotlin.t2.None);
    }

    public final void O0(z30.a<l30.j0> aVar) {
        this.requestAutofillAction = aVar;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final androidx.compose.ui.platform.z0 getClipboard() {
        return this.clipboard;
    }

    public final void P0(long range) {
        n3 n3Var = this.state;
        if (n3Var != null) {
            n3Var.S(range);
        }
        n3 n3Var2 = this.state;
        if (n3Var2 != null) {
            n3Var2.J(z3.INSTANCE.a());
        }
        if (z3.h(range)) {
            return;
        }
        O();
    }

    public final void Q0(n3 n3Var) {
        this.state = n3Var;
    }

    public final o4.m R() {
        return !Y() ? o4.m.INSTANCE : i3.o.a(i3.i.a(o4.m.INSTANCE, new a(null)), this.toolbarRequester, new b(null), new c(null), new z30.l() { // from class: o3.f2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return g2.c(this.f55742a, (InterfaceC2371a0) obj);
            }
        });
    }

    public final void R0(androidx.compose.ui.platform.z2 z2Var) {
        this.textToolbar = z2Var;
    }

    public final void S0(boolean z11) {
        this.textToolbarShownViaProvider = z11;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final f70.o0 getCoroutineScope() {
        return this.coroutineScope;
    }

    public final void T0(TextFieldValue textFieldValue) {
        this.valueState.setValue(textFieldValue);
        this.latestSelection = z3.b(textFieldValue.getSelection());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final u4.e U() {
        return (u4.e) this.currentDragPosition.getValue();
    }

    public final void U0(c6.e1 e1Var) {
        this.visualTransformation = e1Var;
    }

    public final long V(l6.e density) {
        int iB = this.offsetMapping.b(z3.n(p0().getSelection()));
        n3 n3Var = this.state;
        y5 y5VarN = n3Var != null ? n3Var.n() : null;
        kotlin.jvm.internal.s.f(y5VarN);
        TextLayoutResult value = y5VarN.getValue();
        u4.g gVarE = value.e(f40.k.n(iB, 0, value.getLayoutInput().getText().length()));
        return u4.e.e((((long) Float.floatToRawIntBits(gVarE.getLeft() + (density.O1(k4.a()) / 2))) << 32) | (((long) Float.floatToRawIntBits(gVarE.getBottom())) & 4294967295L));
    }

    public final void V0() {
        n3 n3Var;
        g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        z30.l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
        androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
        try {
            if (Y() && ((n3Var = this.state) == null || n3Var.C())) {
                l30.j0 j0Var = l30.j0.f45804a;
                companion.l(gVarD, gVarE, lVarG);
                if (n2.q0.isNewContextMenuEnabled) {
                    this.toolbarRequester.f();
                } else {
                    W0();
                }
            }
        } finally {
            companion.l(gVarD, gVarE, lVarG);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final kotlin.s2 W() {
        return (kotlin.s2) this.draggingHandle.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean X() {
        return ((Boolean) this.editable.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object X0(kotlin.coroutines.Continuation<? super l30.j0> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof o3.g2.m
            if (r0 == 0) goto L13
            r0 = r5
            o3.g2$m r0 = (o3.g2.m) r0
            int r1 = r0.f55814d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f55814d = r1
            goto L18
        L13:
            o3.g2$m r0 = new o3.g2$m
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f55812b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f55814d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.f55811a
            o3.g2 r0 = (o3.g2) r0
            l30.v.b(r5)
            goto L4e
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            l30.v.b(r5)
            androidx.compose.ui.platform.z0 r5 = r4.clipboard
            if (r5 == 0) goto L57
            boolean r5 = s2.b.c(r5)
            if (r5 != r3) goto L57
            r0.f55811a = r4
            r0.f55814d = r3
            java.lang.Object r5 = o3.g3.x(r4, r0)
            if (r5 != r1) goto L4d
            return r1
        L4d:
            r0 = r4
        L4e:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r0.J0(r5)
        L57:
            l30.j0 r5 = l30.j0.f45804a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.g2.X0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Y() {
        return ((Boolean) this.enabled.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final t4.d0 getFocusRequester() {
        return this.focusRequester;
    }

    public final float a0(boolean isStartHandle) {
        y5 y5VarN;
        TextLayoutResult value;
        int iN = isStartHandle ? z3.n(p0().getSelection()) : z3.i(p0().getSelection());
        n3 n3Var = this.state;
        if (n3Var == null || (y5VarN = n3Var.n()) == null || (value = y5VarN.getValue()) == null) {
            return 0.0f;
        }
        return x5.b(value, iN);
    }

    public final long b0(boolean isStartHandle) {
        y5 y5VarN;
        TextLayoutResult value;
        n3 n3Var = this.state;
        if (n3Var == null || (y5VarN = n3Var.n()) == null || (value = y5VarN.getValue()) == null) {
            return u4.e.INSTANCE.b();
        }
        x5.e eVarO0 = o0();
        if (eVarO0 == null) {
            return u4.e.INSTANCE.b();
        }
        if (!kotlin.jvm.internal.s.e(eVarO0.getText(), value.getLayoutInput().getText().getText())) {
            return u4.e.INSTANCE.b();
        }
        long selection = p0().getSelection();
        return l3.b(value, this.offsetMapping.b(isStartHandle ? z3.n(selection) : z3.i(selection)), isStartHandle, z3.m(p0().getSelection()));
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final c5.a getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public final z3 getLatestSelection() {
        return this.latestSelection;
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public final t getMouseSelectionObserver() {
        return this.mouseSelectionObserver;
    }

    /* JADX INFO: renamed from: h0, reason: from getter */
    public final c6.i0 getOffsetMapping() {
        return this.offsetMapping;
    }

    public final z30.l<TextFieldValue, l30.j0> i0() {
        return this.onValueChange;
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final w getPlatformSelectionBehaviors() {
        return this.platformSelectionBehaviors;
    }

    /* JADX INFO: renamed from: k0, reason: from getter */
    public final n3 getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public final androidx.compose.ui.platform.z2 getTextToolbar() {
        return this.textToolbar;
    }

    public final boolean m0() {
        if (n2.q0.isNewContextMenuEnabled) {
            return this.textToolbarShownViaProvider;
        }
        androidx.compose.ui.platform.z2 z2Var = this.textToolbar;
        return (z2Var != null ? z2Var.getStatus() : null) == androidx.compose.ui.platform.b3.Shown;
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public final g4 getTouchSelectionObserver() {
        return this.touchSelectionObserver;
    }

    public final x5.e o0() {
        e4 textDelegate;
        n3 n3Var = this.state;
        if (n3Var == null || (textDelegate = n3Var.getTextDelegate()) == null) {
            return null;
        }
        return textDelegate.getText();
    }

    public final TextFieldValue p0() {
        return this.valueState.getValue();
    }

    public final g4 q0(boolean isStartHandle) {
        return new g(isStartHandle);
    }

    public final void r0() {
        androidx.compose.ui.platform.z2 z2Var;
        if (n2.q0.isNewContextMenuEnabled) {
            this.toolbarRequester.b();
            return;
        }
        androidx.compose.ui.platform.z2 z2Var2 = this.textToolbar;
        if ((z2Var2 != null ? z2Var2.getStatus() : null) != androidx.compose.ui.platform.b3.Shown || (z2Var = this.textToolbar) == null) {
            return;
        }
        z2Var.hide();
    }

    public final boolean t0() {
        return !kotlin.jvm.internal.s.e(this.oldValue.l(), p0().l());
    }

    public final void v() {
        z30.a<l30.j0> aVar = this.requestAutofillAction;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final boolean w() {
        return X() && z3.h(p0().getSelection());
    }

    public final f70.b2 w0() {
        f70.o0 o0Var = this.coroutineScope;
        if (o0Var != null) {
            return f70.k.d(o0Var, null, f70.q0.UNDISPATCHED, new j(null), 1, null);
        }
        return null;
    }

    public final boolean x() {
        androidx.compose.ui.platform.z0 z0Var;
        return e0() && !s0() && (z0Var = this.clipboard) != null && s2.b.d(z0Var);
    }

    public final void x0(x5.e text) {
        if (X()) {
            x5.e eVarQ = c6.u0.c(p0(), p0().l().length()).q(text).q(c6.u0.b(p0(), p0().l().length()));
            int iL = z3.l(p0().getSelection()) + text.length();
            this.onValueChange.invoke(G(eVarQ, a4.b(iL, iL)));
            H0(kotlin.t2.None);
            w6 w6Var = this.undoManager;
            if (w6Var != null) {
                w6Var.a();
            }
        }
    }

    public final boolean y() {
        androidx.compose.ui.platform.z0 z0Var;
        return e0() && X() && !s0() && (z0Var = this.clipboard) != null && s2.b.d(z0Var);
    }

    public final void y0() {
        TextFieldValue textFieldValueG = G(p0().getText(), a4.b(0, p0().l().length()));
        this.onValueChange.invoke(textFieldValueG);
        this.latestSelection = z3.b(textFieldValueG.getSelection());
        this.oldValue = TextFieldValue.h(this.oldValue, null, textFieldValueG.getSelection(), null, 5, null);
        M(true);
    }

    public final boolean z() {
        androidx.compose.ui.platform.z0 z0Var;
        return X() && d0() && (z0Var = this.clipboard) != null && s2.b.c(z0Var);
    }

    public final void z0(androidx.compose.ui.platform.z0 z0Var) {
        this.clipboard = z0Var;
    }

    public g2(w6 w6Var) {
        this.undoManager = w6Var;
        this.offsetMapping = a7.d();
        this.onValueChange = new z30.l() { // from class: o3.e2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return g2.v0((TextFieldValue) obj);
            }
        };
        this.valueState = C3886n5.e(new TextFieldValue((String) null, 0L, (z3) null, 7, (DefaultConstructorMarker) null), null, 2, null);
        this.visualTransformation = c6.e1.INSTANCE.c();
        Boolean bool = Boolean.TRUE;
        this.editable = C3886n5.e(bool, null, 2, null);
        this.enabled = C3886n5.e(bool, null, 2, null);
        e.Companion companion = u4.e.INSTANCE;
        this.dragBeginPosition = companion.c();
        this.dragTotalDistance = companion.c();
        this.draggingHandle = C3886n5.e(null, null, 2, null);
        this.currentDragPosition = C3886n5.e(null, null, 2, null);
        this.previousRawDragOffset = -1;
        this.oldValue = new TextFieldValue((String) null, 0L, (z3) null, 7, (DefaultConstructorMarker) null);
        this.hasAvailableTextToPaste = C3886n5.e(Boolean.FALSE, null, 2, null);
        this.toolbarRequester = new i3.t();
        this.touchSelectionObserver = new l();
        this.mouseSelectionObserver = new i();
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"o3/g2$e", "Lc3/g4;", "Lu4/e;", "point", "Ll30/j0;", "l", "(J)V", "n", "()V", "startPoint", "Lo3/r0;", "selectionAdjustment", "m", "(JLo3/r0;)V", "delta", "o", "k", "onCancel", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements g4 {
        e() {
        }

        @Override // kotlin.g4
        public void k() {
            g2.this.D0(null);
            g2.this.B0(null);
        }

        @Override // kotlin.g4
        public void m(long startPoint, r0 selectionAdjustment) {
            y5 y5VarN;
            long jA = e1.a(g2.this.b0(true));
            n3 state = g2.this.getState();
            if (state == null || (y5VarN = state.n()) == null) {
                return;
            }
            long jK = y5VarN.k(jA);
            g2.this.dragBeginPosition = jK;
            g2.this.B0(u4.e.d(jK));
            g2.this.dragTotalDistance = u4.e.INSTANCE.c();
            g2.this.D0(kotlin.s2.Cursor);
            g2.this.Y0(false);
        }

        @Override // kotlin.g4
        public void n() {
            g2.this.D0(null);
            g2.this.B0(null);
        }

        @Override // kotlin.g4
        public void o(long delta) {
            y5 y5VarN;
            c5.a hapticFeedBack;
            g2 g2Var = g2.this;
            g2Var.dragTotalDistance = u4.e.q(g2Var.dragTotalDistance, delta);
            n3 state = g2.this.getState();
            if (state == null || (y5VarN = state.n()) == null) {
                return;
            }
            g2 g2Var2 = g2.this;
            g2Var2.B0(u4.e.d(u4.e.q(g2Var2.dragBeginPosition, g2Var2.dragTotalDistance)));
            c6.i0 offsetMapping = g2Var2.getOffsetMapping();
            u4.e eVarU = g2Var2.U();
            kotlin.jvm.internal.s.f(eVarU);
            int iA = offsetMapping.a(y5.e(y5VarN, eVarU.getPackedValue(), false, 2, null));
            long jB = a4.b(iA, iA);
            if (z3.g(jB, g2Var2.p0().getSelection())) {
                return;
            }
            n3 state2 = g2Var2.getState();
            if ((state2 == null || state2.C()) && (hapticFeedBack = g2Var2.getHapticFeedBack()) != null) {
                hapticFeedBack.a(c5.b.INSTANCE.j());
            }
            g2Var2.i0().invoke(g2Var2.G(g2Var2.p0().getText(), jB));
            g2Var2.K0(z3.b(jB));
        }

        @Override // kotlin.g4
        public void onCancel() {
        }

        @Override // kotlin.g4
        public void l(long point) {
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"o3/g2$g", "Lc3/g4;", "Lu4/e;", "point", "Ll30/j0;", "l", "(J)V", "n", "()V", "startPoint", "Lo3/r0;", "selectionAdjustment", "m", "(JLo3/r0;)V", "delta", "o", "k", "onCancel", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements g4 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f55786b;

        g(boolean z11) {
            this.f55786b = z11;
        }

        @Override // kotlin.g4
        public void k() {
            g2.this.D0(null);
            g2.this.B0(null);
            g2.this.Y0(true);
        }

        @Override // kotlin.g4
        public void l(long point) {
            y5 y5VarN;
            g2.this.D0(this.f55786b ? kotlin.s2.SelectionStart : kotlin.s2.SelectionEnd);
            long jA = e1.a(g2.this.b0(this.f55786b));
            n3 state = g2.this.getState();
            if (state == null || (y5VarN = state.n()) == null) {
                return;
            }
            long jK = y5VarN.k(jA);
            g2.this.dragBeginPosition = jK;
            g2.this.B0(u4.e.d(jK));
            g2.this.dragTotalDistance = u4.e.INSTANCE.c();
            g2.this.previousRawDragOffset = -1;
            n3 state2 = g2.this.getState();
            if (state2 != null) {
                state2.M(true);
            }
            g2.this.Y0(false);
        }

        @Override // kotlin.g4
        public void n() {
            g2.this.D0(null);
            g2.this.B0(null);
            g2.this.Y0(true);
        }

        @Override // kotlin.g4
        public void o(long delta) {
            g2 g2Var = g2.this;
            g2Var.dragTotalDistance = u4.e.q(g2Var.dragTotalDistance, delta);
            g2 g2Var2 = g2.this;
            g2Var2.B0(u4.e.d(u4.e.q(g2Var2.dragBeginPosition, g2.this.dragTotalDistance)));
            g2 g2Var3 = g2.this;
            TextFieldValue textFieldValueP0 = g2Var3.p0();
            u4.e eVarU = g2.this.U();
            kotlin.jvm.internal.s.f(eVarU);
            g2Var3.Z0(textFieldValueP0, eVarU.getPackedValue(), false, this.f55786b, r0.INSTANCE.k(), true);
            g2.this.Y0(false);
        }

        @Override // kotlin.g4
        public void onCancel() {
        }

        @Override // kotlin.g4
        public void m(long startPoint, r0 selectionAdjustment) {
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0004R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"o3/g2$l", "Lc3/g4;", "Ll30/j0;", "a", "()V", "Lu4/e;", "point", "l", "(J)V", "n", "startPoint", "Lo3/r0;", "selectionAdjustment", "m", "(JLo3/r0;)V", "delta", "o", "k", "onCancel", "", "Z", "isLongPressSelectionOnly", "Lx5/z3;", "b", "Lx5/z3;", "runningSelection", "c", "Lo3/r0;", "selectionAdjustmentMode", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class l implements g4 {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private z3 runningSelection;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean isLongPressSelectionOnly = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private r0 selectionAdjustmentMode = r0.INSTANCE.l();

        l() {
        }

        private final void a() {
            g2.this.D0(null);
            g2.this.B0(null);
            this.selectionAdjustmentMode = r0.INSTANCE.l();
            g2.this.Y0(true);
            z3 z3Var = this.runningSelection;
            boolean zH = z3.h(z3Var != null ? z3Var.getPackedValue() : g2.this.p0().getSelection());
            g2.this.H0(zH ? kotlin.t2.Cursor : kotlin.t2.Selection);
            n3 state = g2.this.getState();
            if (state != null) {
                state.W(!zH && g3.y(g2.this, true));
            }
            n3 state2 = g2.this.getState();
            if (state2 != null) {
                state2.V(!zH && g3.y(g2.this, false));
            }
            n3 state3 = g2.this.getState();
            if (state3 != null) {
                state3.T(zH && g3.y(g2.this, true));
            }
            if (this.isLongPressSelectionOnly) {
                g2 g2Var = g2.this;
                g2Var.u0(g2Var.dragBeginSelection);
            }
            g2.this.dragBeginSelection = null;
        }

        @Override // kotlin.g4
        public void k() {
            a();
        }

        @Override // kotlin.g4
        public void m(long startPoint, r0 selectionAdjustment) {
            long j11;
            y5 y5VarN;
            y5 y5VarN2;
            if (g2.this.Y() && g2.this.W() == null) {
                g2.this.D0(kotlin.s2.SelectionEnd);
                g2.this.previousRawDragOffset = -1;
                this.isLongPressSelectionOnly = true;
                this.selectionAdjustmentMode = selectionAdjustment;
                g2.this.r0();
                n3 state = g2.this.getState();
                if (state == null || (y5VarN2 = state.n()) == null || !y5VarN2.g(startPoint)) {
                    j11 = startPoint;
                    n3 state2 = g2.this.getState();
                    if (state2 != null && (y5VarN = state2.n()) != null) {
                        g2 g2Var = g2.this;
                        int iA = g2Var.getOffsetMapping().a(y5.e(y5VarN, j11, false, 2, null));
                        TextFieldValue textFieldValueG = g2Var.G(g2Var.p0().getText(), a4.b(iA, iA));
                        g2Var.M(false);
                        c5.a hapticFeedBack = g2Var.getHapticFeedBack();
                        if (hapticFeedBack != null) {
                            hapticFeedBack.a(c5.b.INSTANCE.j());
                        }
                        g2Var.i0().invoke(textFieldValueG);
                        g2Var.K0(z3.b(textFieldValueG.getSelection()));
                    }
                    this.isLongPressSelectionOnly = false;
                } else {
                    if (g2.this.p0().l().length() == 0) {
                        return;
                    }
                    g2.this.M(false);
                    g2 g2Var2 = g2.this;
                    long jZ0 = g2Var2.Z0(TextFieldValue.h(g2Var2.p0(), null, z3.INSTANCE.a(), null, 5, null), startPoint, true, false, this.selectionAdjustmentMode, true);
                    j11 = startPoint;
                    g2.this.dragBeginSelection = z3.b(jZ0);
                    this.runningSelection = z3.b(jZ0);
                }
                g2.this.H0(kotlin.t2.None);
                g2.this.dragBeginPosition = j11;
                g2 g2Var3 = g2.this;
                g2Var3.B0(u4.e.d(g2Var3.dragBeginPosition));
                g2.this.dragTotalDistance = u4.e.INSTANCE.c();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x00b4  */
        @Override // kotlin.g4
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void o(long r10) {
            /*
                Method dump skipped, instruction units count: 276
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: o3.g2.l.o(long):void");
        }

        @Override // kotlin.g4
        public void onCancel() {
            a();
        }

        @Override // kotlin.g4
        public void n() {
        }

        @Override // kotlin.g4
        public void l(long point) {
        }
    }

    public /* synthetic */ g2(w6 w6Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : w6Var);
    }
}
