package b70;

import a70.f;
import com.adyen.threeds2.R;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PersistentVectorBuilder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010(\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010*\n\u0002\b\u0012\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B?\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b \u0010!JA\u0010&\u001a\u00020%2\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b&\u0010'JA\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010+J?\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010,\u001a\u00020\n2\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070-H\u0002¢\u0006\u0004\b/\u00100JG\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00101\u001a\u00020\n2\u0014\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0006H\u0002¢\u0006\u0004\b3\u00104JO\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00101\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0014\u00105\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060-H\u0002¢\u0006\u0004\b6\u00107J1\u00109\u001a\u00020%2\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00108\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0002¢\u0006\u0004\b9\u0010:JI\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J]\u0010D\u001a\u00020%2\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?2\u0006\u00108\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n2\u0016\u00102\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010B\u001a\u00020\n2\u000e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bD\u0010EJW\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010F\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n2\u0016\u00102\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010B\u001a\u00020\n2\u000e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bG\u0010HJm\u0010K\u001a\u00020%2\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?2\u0006\u00108\u001a\u00020\n2\u000e\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010J\u001a\u00020\n2\u0016\u00102\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010B\u001a\u00020\n2\u000e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bK\u0010LJ\u001f\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\bM\u0010NJ;\u0010O\u001a\u0004\u0018\u00010\u00072\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00101\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\bO\u0010PJ?\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\u0006\u0010Q\u001a\u00020;H\u0002¢\u0006\u0004\bR\u0010SJ1\u0010T\u001a\u00020%2\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00101\u001a\u00020\n2\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\bT\u0010UJA\u0010V\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\n2\u0006\u00101\u001a\u00020\n2\u0006\u0010Q\u001a\u00020;H\u0002¢\u0006\u0004\bV\u0010SJ#\u0010Y\u001a\u00020\u00152\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150WH\u0002¢\u0006\u0004\bY\u0010ZJ1\u0010[\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b[\u0010\u001cJ7\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u00108\u001a\u00020\n2\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b\\\u0010]J3\u0010`\u001a\u00020\n2\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150W2\u0006\u0010^\u001a\u00020\n2\u0006\u0010_\u001a\u00020;H\u0002¢\u0006\u0004\b`\u0010aJC\u0010c\u001a\u00020\n2\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150W2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010b\u001a\u00020\n2\u0006\u0010_\u001a\u00020;H\u0002¢\u0006\u0004\bc\u0010dJw\u0010h\u001a\u00020\n2\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150W2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010b\u001a\u00020\n2\u0006\u0010e\u001a\u00020\n2\u0006\u0010_\u001a\u00020;2\u0014\u0010g\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060f2\u0014\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060fH\u0002¢\u0006\u0004\bh\u0010iJG\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\u0006\u0010j\u001a\u00028\u00002\u0006\u0010k\u001a\u00020;H\u0002¢\u0006\u0004\bl\u0010>J%\u0010n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060m2\u0006\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020\nH\u0000¢\u0006\u0004\bp\u0010\u000fJ\u0015\u0010q\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\bq\u0010rJ\u0017\u0010s\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\bs\u0010tJ\u001d\u0010u\u001a\u00020\u00152\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?H\u0016¢\u0006\u0004\bu\u0010vJ\u001f\u0010s\u001a\u00020%2\u0006\u00108\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\bs\u0010wJ%\u0010u\u001a\u00020\u00152\u0006\u00108\u001a\u00020\n2\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?H\u0016¢\u0006\u0004\bu\u0010xJ\u0018\u0010y\u001a\u00028\u00002\u0006\u00108\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010{\u001a\u00028\u00002\u0006\u00108\u001a\u00020\nH\u0016¢\u0006\u0004\b{\u0010zJ\u001d\u0010|\u001a\u00020\u00152\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?H\u0016¢\u0006\u0004\b|\u0010vJ!\u0010}\u001a\u00020\u00152\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150W¢\u0006\u0004\b}\u0010ZJ \u0010~\u001a\u00028\u00002\u0006\u00108\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0080\u0001H\u0096\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0019\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0083\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J \u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0083\u00012\u0006\u00108\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0084\u0001\u0010oR&\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0086\u0001\u0010*\u001a\u0005\b\u0087\u0001\u0010\u000f\"\u0006\b\u0088\u0001\u0010\u0089\u0001R!\u0010\u008c\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008f\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b{\u0010\u008e\u0001RD\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0011\u0010\u0090\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0000@BX\u0080\u000e¢\u0006\u0017\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0005\b\u0093\u0001\u0010!\"\u0006\b\u0094\u0001\u0010\u0095\u0001R?\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000f\u0010\u0090\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0000@BX\u0080\u000e¢\u0006\u0016\n\u0005\bj\u0010\u0092\u0001\u001a\u0005\b\u0096\u0001\u0010!\"\u0006\b\u0097\u0001\u0010\u0095\u0001R&\u0010\u0010\u001a\u00020\n2\u0007\u0010\u0090\u0001\u001a\u00020\n8\u0016@RX\u0096\u000e¢\u0006\r\n\u0004\bM\u0010*\u001a\u0005\b\u008a\u0001\u0010\u000f¨\u0006\u0098\u0001"}, d2 = {"Lb70/g;", "E", "Lkotlin/collections/h;", "La70/f$a;", "La70/f;", "vector", "", "", "vectorRoot", "vectorTail", "", "rootShift", "<init>", "(La70/f;[Ljava/lang/Object;[Ljava/lang/Object;I)V", "T", "()I", "size", "a0", "(I)I", "Z", "buffer", "", "q", "([Ljava/lang/Object;)Z", "t", "([Ljava/lang/Object;)[Ljava/lang/Object;", "distance", "v", "([Ljava/lang/Object;I)[Ljava/lang/Object;", "element", "A", "(Ljava/lang/Object;)[Ljava/lang/Object;", "x", "()[Ljava/lang/Object;", "root", "filledTail", "newTail", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)V", "tail", "shift", "I", "([Ljava/lang/Object;[Ljava/lang/Object;I)[Ljava/lang/Object;", "bufferIndex", "", "sourceIterator", "g", "([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;", "rootSize", "buffers", "G", "([Ljava/lang/Object;I[[Ljava/lang/Object;)[Ljava/lang/Object;", "buffersIterator", "F", "([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;", "index", "p", "([Ljava/lang/Object;ILjava/lang/Object;)V", "Lb70/d;", "elementCarry", "o", "([Ljava/lang/Object;IILjava/lang/Object;Lb70/d;)[Ljava/lang/Object;", "", "elements", "rightShift", "nullBuffers", "nextBuffer", "n", "(Ljava/util/Collection;II[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "startLeafIndex", "X", "(II[[Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;", "startBuffer", "startBufferSize", "Y", "(Ljava/util/Collection;I[Ljava/lang/Object;I[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "f", "(I)[Ljava/lang/Object;", "Q", "([Ljava/lang/Object;III)Ljava/lang/Object;", "tailCarry", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "([Ljava/lang/Object;IILb70/d;)[Ljava/lang/Object;", m20.a.f49006c, "([Ljava/lang/Object;II)V", "C", "Lkotlin/Function1;", "predicate", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lz30/l;)Z", "R", "B", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "tailSize", "bufferRef", "N", "(Lz30/l;ILb70/d;)I", "bufferSize", "K", "(Lz30/l;[Ljava/lang/Object;ILb70/d;)I", "toBufferSize", "", "recyclableBuffers", "J", "(Lz30/l;[Ljava/lang/Object;IILb70/d;Ljava/util/List;Ljava/util/List;)I", "e", "oldElementCarry", "U", "", "r", "(I)Ljava/util/ListIterator;", "h", "build", "()La70/f;", "add", "(Ljava/lang/Object;)Z", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/lang/Object;)V", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "c", "removeAll", "O", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "a", "l", "setRootShift$kotlinx_collections_immutable", "(I)V", "b", "La70/f;", "builtVector", "Le70/f;", "Le70/f;", "ownership", "value", "d", "[Ljava/lang/Object;", "j", "V", "([Ljava/lang/Object;)V", "m", "W", "kotlinx-collections-immutable"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g<E> extends kotlin.collections.h<E> implements f.a<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int rootShift;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a70.f<? extends E> builtVector;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private e70.f ownership;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Object[] root;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Object[] tail;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int size;

    public g(a70.f<? extends E> vector, Object[] objArr, Object[] vectorTail, int i11) {
        s.i(vector, "vector");
        s.i(vectorTail, "vectorTail");
        this.rootShift = i11;
        this.builtVector = vector;
        this.ownership = new e70.f();
        this.root = objArr;
        this.tail = vectorTail;
        this.size = vector.size();
    }

    private final Object[] A(Object element) {
        Object[] objArr = new Object[33];
        objArr[0] = element;
        objArr[32] = this.ownership;
        return objArr;
    }

    private final Object[] B(Object[] root, int index, int shift) {
        if (shift < 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (shift == 0) {
            return root;
        }
        int iA = m.a(index, shift);
        Object obj = root[iA];
        s.g(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objB = B((Object[]) obj, index, shift - 5);
        if (iA < 31) {
            int i11 = iA + 1;
            if (root[i11] != null) {
                if (q(root)) {
                    n.y(root, null, i11, 32);
                }
                root = n.n(root, x(), 0, 0, i11);
            }
        }
        if (objB == root[iA]) {
            return root;
        }
        Object[] objArrT = t(root);
        objArrT[iA] = objB;
        return objArrT;
    }

    private final Object[] C(Object[] root, int shift, int rootSize, d tailCarry) {
        Object[] objArrC;
        int iA = m.a(rootSize - 1, shift);
        if (shift == 5) {
            tailCarry.b(root[iA]);
            objArrC = null;
        } else {
            Object obj = root[iA];
            s.g(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrC = C((Object[]) obj, shift - 5, rootSize, tailCarry);
        }
        if (objArrC == null && iA == 0) {
            return null;
        }
        Object[] objArrT = t(root);
        objArrT[iA] = objArrC;
        return objArrT;
    }

    private final void D(Object[] root, int rootSize, int shift) {
        if (shift == 0) {
            V(null);
            if (root == null) {
                root = new Object[0];
            }
            W(root);
            this.size = rootSize;
            this.rootShift = shift;
            return;
        }
        d dVar = new d(null);
        s.f(root);
        Object[] objArrC = C(root, shift, rootSize, dVar);
        s.f(objArrC);
        Object value = dVar.getValue();
        s.g(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        W((Object[]) value);
        this.size = rootSize;
        if (objArrC[1] == null) {
            V((Object[]) objArrC[0]);
            this.rootShift = shift - 5;
        } else {
            V(objArrC);
            this.rootShift = shift;
        }
    }

    private final Object[] F(Object[] root, int rootSize, int shift, Iterator<Object[]> buffersIterator) {
        if (!buffersIterator.hasNext()) {
            throw new IllegalStateException("Check failed.");
        }
        if (shift < 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (shift == 0) {
            return buffersIterator.next();
        }
        Object[] objArrT = t(root);
        int iA = m.a(rootSize, shift);
        int i11 = shift - 5;
        objArrT[iA] = F((Object[]) objArrT[iA], rootSize, i11, buffersIterator);
        while (true) {
            iA++;
            if (iA >= 32 || !buffersIterator.hasNext()) {
                break;
            }
            objArrT[iA] = F((Object[]) objArrT[iA], 0, i11, buffersIterator);
        }
        return objArrT;
    }

    private final Object[] G(Object[] root, int rootSize, Object[][] buffers) {
        Iterator<Object[]> itA = kotlin.jvm.internal.c.a(buffers);
        int i11 = rootSize >> 5;
        int i12 = this.rootShift;
        Object[] objArrF = i11 < (1 << i12) ? F(root, rootSize, i12, itA) : t(root);
        while (itA.hasNext()) {
            this.rootShift += 5;
            objArrF = A(objArrF);
            int i13 = this.rootShift;
            F(objArrF, 1 << i13, i13, itA);
        }
        return objArrF;
    }

    private final void H(Object[] root, Object[] filledTail, Object[] newTail) {
        int size = size() >> 5;
        int i11 = this.rootShift;
        if (size > (1 << i11)) {
            V(I(A(root), filledTail, this.rootShift + 5));
            W(newTail);
            this.rootShift += 5;
            this.size = size() + 1;
            return;
        }
        if (root == null) {
            V(filledTail);
            W(newTail);
            this.size = size() + 1;
        } else {
            V(I(root, filledTail, i11));
            W(newTail);
            this.size = size() + 1;
        }
    }

    private final Object[] I(Object[] root, Object[] tail, int shift) {
        int iA = m.a(size() - 1, shift);
        Object[] objArrT = t(root);
        if (shift == 5) {
            objArrT[iA] = tail;
            return objArrT;
        }
        objArrT[iA] = I((Object[]) objArrT[iA], tail, shift - 5);
        return objArrT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int J(z30.l<? super E, Boolean> predicate, Object[] buffer, int bufferSize, int toBufferSize, d bufferRef, List<Object[]> recyclableBuffers, List<Object[]> buffers) {
        if (q(buffer)) {
            recyclableBuffers.add(buffer);
        }
        Object value = bufferRef.getValue();
        s.g(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        Object[] objArrRemove = objArr;
        for (int i11 = 0; i11 < bufferSize; i11++) {
            Object obj = buffer[i11];
            if (!predicate.invoke(obj).booleanValue()) {
                if (toBufferSize == 32) {
                    objArrRemove = !recyclableBuffers.isEmpty() ? recyclableBuffers.remove(recyclableBuffers.size() - 1) : x();
                    toBufferSize = 0;
                }
                objArrRemove[toBufferSize] = obj;
                toBufferSize++;
            }
        }
        bufferRef.b(objArrRemove);
        if (objArr != bufferRef.getValue()) {
            buffers.add(objArr);
        }
        return toBufferSize;
    }

    private final int K(z30.l<? super E, Boolean> predicate, Object[] buffer, int bufferSize, d bufferRef) {
        Object[] objArrT = buffer;
        int i11 = bufferSize;
        boolean z11 = false;
        for (int i12 = 0; i12 < bufferSize; i12++) {
            Object obj = buffer[i12];
            if (predicate.invoke(obj).booleanValue()) {
                if (!z11) {
                    objArrT = t(buffer);
                    z11 = true;
                    i11 = i12;
                }
            } else if (z11) {
                objArrT[i11] = obj;
                i11++;
            }
        }
        bufferRef.b(objArrT);
        return i11;
    }

    private final boolean L(z30.l<? super E, Boolean> predicate) {
        Object[] objArrF;
        int iZ = Z();
        d dVar = new d(null);
        if (this.root == null) {
            return N(predicate, iZ, dVar) != iZ;
        }
        ListIterator<Object[]> listIteratorR = r(0);
        int iK = 32;
        while (iK == 32 && listIteratorR.hasNext()) {
            iK = K(predicate, listIteratorR.next(), 32, dVar);
        }
        if (iK == 32) {
            e70.a.a(!listIteratorR.hasNext());
            int iN = N(predicate, iZ, dVar);
            if (iN == 0) {
                D(this.root, size(), this.rootShift);
            }
            return iN != iZ;
        }
        int iPreviousIndex = listIteratorR.previousIndex() << 5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iJ = iK;
        while (listIteratorR.hasNext()) {
            iJ = J(predicate, listIteratorR.next(), 32, iJ, dVar, arrayList2, arrayList);
        }
        int iJ2 = J(predicate, this.tail, iZ, iJ, dVar, arrayList2, arrayList);
        Object value = dVar.getValue();
        s.g(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        n.y(objArr, null, iJ2, 32);
        if (arrayList.isEmpty()) {
            objArrF = this.root;
            s.f(objArrF);
        } else {
            objArrF = F(this.root, iPreviousIndex, this.rootShift, arrayList.iterator());
        }
        int size = iPreviousIndex + (arrayList.size() << 5);
        V(R(objArrF, size));
        W(objArr);
        this.size = size + iJ2;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean M(Collection collection, Object obj) {
        return collection.contains(obj);
    }

    private final int N(z30.l<? super E, Boolean> predicate, int tailSize, d bufferRef) {
        int iK = K(predicate, this.tail, tailSize, bufferRef);
        if (iK == tailSize) {
            e70.a.a(bufferRef.getValue() == this.tail);
            return tailSize;
        }
        Object value = bufferRef.getValue();
        s.g(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        n.y(objArr, null, iK, tailSize);
        W(objArr);
        this.size = size() - (tailSize - iK);
        return iK;
    }

    private final Object[] P(Object[] root, int shift, int index, d tailCarry) {
        int iA = m.a(index, shift);
        if (shift == 0) {
            Object obj = root[iA];
            Object[] objArrN = n.n(root, t(root), iA, iA + 1, 32);
            objArrN[31] = tailCarry.getValue();
            tailCarry.b(obj);
            return objArrN;
        }
        int iA2 = root[31] == null ? m.a(T() - 1, shift) : 31;
        Object[] objArrT = t(root);
        int i11 = shift - 5;
        int i12 = iA + 1;
        if (i12 <= iA2) {
            while (true) {
                Object obj2 = objArrT[iA2];
                s.g(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrT[iA2] = P((Object[]) obj2, i11, 0, tailCarry);
                if (iA2 == i12) {
                    break;
                }
                iA2--;
            }
        }
        Object obj3 = objArrT[iA];
        s.g(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrT[iA] = P((Object[]) obj3, i11, index, tailCarry);
        return objArrT;
    }

    private final Object Q(Object[] root, int rootSize, int shift, int index) {
        int size = size() - rootSize;
        e70.a.a(index < size);
        if (size == 1) {
            Object obj = this.tail[0];
            D(root, rootSize, shift);
            return obj;
        }
        Object[] objArr = this.tail;
        Object obj2 = objArr[index];
        Object[] objArrN = n.n(objArr, t(objArr), index, index + 1, size);
        objArrN[size - 1] = null;
        V(root);
        W(objArrN);
        this.size = (rootSize + size) - 1;
        this.rootShift = shift;
        return obj2;
    }

    private final Object[] R(Object[] root, int size) {
        if ((size & 31) != 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (size == 0) {
            this.rootShift = 0;
            return null;
        }
        int i11 = size - 1;
        while (true) {
            int i12 = this.rootShift;
            if ((i11 >> i12) != 0) {
                return B(root, i11, i12);
            }
            this.rootShift = i12 - 5;
            Object[] objArr = root[0];
            s.g(objArr, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            root = objArr;
        }
    }

    private final int T() {
        if (size() <= 32) {
            return 0;
        }
        return m.c(size());
    }

    private final Object[] U(Object[] root, int shift, int index, E e11, d oldElementCarry) {
        int iA = m.a(index, shift);
        Object[] objArrT = t(root);
        if (shift != 0) {
            Object obj = objArrT[iA];
            s.g(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrT[iA] = U((Object[]) obj, shift - 5, index, e11, oldElementCarry);
            return objArrT;
        }
        if (objArrT != root) {
            ((AbstractList) this).modCount++;
        }
        oldElementCarry.b(objArrT[iA]);
        objArrT[iA] = e11;
        return objArrT;
    }

    private final void V(Object[] objArr) {
        if (objArr != this.root) {
            this.builtVector = null;
            this.root = objArr;
        }
    }

    private final void W(Object[] objArr) {
        if (objArr != this.tail) {
            this.builtVector = null;
            this.tail = objArr;
        }
    }

    private final Object[] X(int startLeafIndex, int rightShift, Object[][] buffers, int nullBuffers, Object[] nextBuffer) {
        if (this.root == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ListIterator<Object[]> listIteratorR = r(T() >> 5);
        while (listIteratorR.previousIndex() != startLeafIndex) {
            Object[] objArrPrevious = listIteratorR.previous();
            n.n(objArrPrevious, nextBuffer, 0, 32 - rightShift, 32);
            nextBuffer = v(objArrPrevious, rightShift);
            nullBuffers--;
            buffers[nullBuffers] = nextBuffer;
        }
        return listIteratorR.previous();
    }

    private final void Y(Collection<? extends E> elements, int index, Object[] startBuffer, int startBufferSize, Object[][] buffers, int nullBuffers, Object[] nextBuffer) {
        Object[] objArrX;
        if (nullBuffers < 1) {
            throw new IllegalStateException("Check failed.");
        }
        Object[] objArrT = t(startBuffer);
        buffers[0] = objArrT;
        int i11 = index & 31;
        int size = ((index + elements.size()) - 1) & 31;
        int i12 = (startBufferSize - i11) + size;
        if (i12 < 32) {
            n.n(objArrT, nextBuffer, size + 1, i11, startBufferSize);
        } else {
            int i13 = i12 - 31;
            if (nullBuffers == 1) {
                objArrX = objArrT;
            } else {
                objArrX = x();
                nullBuffers--;
                buffers[nullBuffers] = objArrX;
            }
            int i14 = startBufferSize - i13;
            n.n(objArrT, nextBuffer, 0, i14, startBufferSize);
            n.n(objArrT, objArrX, size + 1, i11, i14);
            nextBuffer = objArrX;
        }
        Iterator<? extends E> it = elements.iterator();
        g(objArrT, i11, it);
        for (int i15 = 1; i15 < nullBuffers; i15++) {
            buffers[i15] = g(x(), 0, it);
        }
        g(nextBuffer, 0, it);
    }

    private final int Z() {
        return a0(size());
    }

    private final int a0(int size) {
        return size <= 32 ? size : size - m.c(size);
    }

    private final Object[] f(int index) {
        if (T() <= index) {
            return this.tail;
        }
        Object[] objArr = this.root;
        s.f(objArr);
        for (int i11 = this.rootShift; i11 > 0; i11 -= 5) {
            Object[] objArr2 = objArr[m.a(index, i11)];
            s.g(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] g(Object[] buffer, int bufferIndex, Iterator<? extends Object> sourceIterator) {
        while (bufferIndex < 32 && sourceIterator.hasNext()) {
            buffer[bufferIndex] = sourceIterator.next();
            bufferIndex++;
        }
        return buffer;
    }

    private final void n(Collection<? extends E> elements, int index, int rightShift, Object[][] buffers, int nullBuffers, Object[] nextBuffer) {
        Object[] objArr;
        if (this.root == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i11 = index >> 5;
        Object[] objArrX = X(i11, rightShift, buffers, nullBuffers, nextBuffer);
        int iT = nullBuffers - (((T() >> 5) - 1) - i11);
        if (iT < nullBuffers) {
            Object[] objArr2 = buffers[iT];
            s.f(objArr2);
            objArr = objArr2;
        } else {
            objArr = nextBuffer;
        }
        Y(elements, index, objArrX, 32, buffers, iT, objArr);
    }

    private final Object[] o(Object[] root, int shift, int index, Object element, d elementCarry) {
        Object obj;
        int iA = m.a(index, shift);
        if (shift == 0) {
            elementCarry.b(root[31]);
            Object[] objArrN = n.n(root, t(root), iA + 1, iA, 31);
            objArrN[iA] = element;
            return objArrN;
        }
        Object[] objArrT = t(root);
        int i11 = shift - 5;
        Object obj2 = objArrT[iA];
        s.g(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrT[iA] = o((Object[]) obj2, i11, index, element, elementCarry);
        while (true) {
            iA++;
            if (iA >= 32 || (obj = objArrT[iA]) == null) {
                break;
            }
            s.g(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrT[iA] = o((Object[]) obj, i11, 0, elementCarry.getValue(), elementCarry);
        }
        return objArrT;
    }

    private final void p(Object[] root, int index, E element) {
        int iZ = Z();
        Object[] objArrT = t(this.tail);
        if (iZ < 32) {
            n.n(this.tail, objArrT, index + 1, index, iZ);
            objArrT[index] = element;
            V(root);
            W(objArrT);
            this.size = size() + 1;
            return;
        }
        Object[] objArr = this.tail;
        Object obj = objArr[31];
        n.n(objArr, objArrT, index + 1, index, 31);
        objArrT[index] = element;
        H(root, objArrT, A(obj));
    }

    private final boolean q(Object[] buffer) {
        return buffer.length == 33 && buffer[32] == this.ownership;
    }

    private final ListIterator<Object[]> r(int index) {
        if (this.root == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int iT = T() >> 5;
        e70.d.b(index, iT);
        int i11 = this.rootShift;
        if (i11 == 0) {
            Object[] objArr = this.root;
            s.f(objArr);
            return new j(objArr, index);
        }
        Object[] objArr2 = this.root;
        s.f(objArr2);
        return new l(objArr2, index, iT, i11 / 5);
    }

    private final Object[] t(Object[] buffer) {
        return buffer == null ? x() : q(buffer) ? buffer : n.s(buffer, x(), 0, 0, f40.k.j(buffer.length, 32), 6, null);
    }

    private final Object[] v(Object[] buffer, int distance) {
        return q(buffer) ? n.n(buffer, buffer, distance, 0, 32 - distance) : n.n(buffer, x(), distance, 0, 32 - distance);
    }

    private final Object[] x() {
        Object[] objArr = new Object[33];
        objArr[32] = this.ownership;
        return objArr;
    }

    public final boolean O(z30.l<? super E, Boolean> predicate) {
        s.i(predicate, "predicate");
        boolean zL = L(predicate);
        if (zL) {
            ((AbstractList) this).modCount++;
        }
        return zL;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E element) {
        ((AbstractList) this).modCount++;
        int iZ = Z();
        if (iZ < 32) {
            Object[] objArrT = t(this.tail);
            objArrT[iZ] = element;
            W(objArrT);
            this.size = size() + 1;
        } else {
            H(this.root, this.tail, A(element));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> elements) {
        s.i(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iZ = Z();
        Iterator<? extends E> it = elements.iterator();
        if (32 - iZ >= elements.size()) {
            W(g(t(this.tail), iZ, it));
            this.size = size() + elements.size();
        } else {
            int size = ((elements.size() + iZ) - 1) / 32;
            Object[][] objArr = new Object[size][];
            objArr[0] = g(t(this.tail), iZ, it);
            for (int i11 = 1; i11 < size; i11++) {
                objArr[i11] = g(x(), 0, it);
            }
            V(G(this.root, T(), objArr));
            W(g(x(), 0, it));
            this.size = size() + elements.size();
        }
        return true;
    }

    @Override // kotlin.collections.h
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @Override // a70.f.a
    public a70.f<E> build() {
        e eVar = this.builtVector;
        if (eVar == null) {
            Object[] objArr = this.root;
            Object[] objArr2 = this.tail;
            this.ownership = new e70.f();
            if (objArr != null) {
                eVar = new e(objArr, objArr2, size(), this.rootShift);
            } else if (objArr2.length == 0) {
                eVar = (a70.f<? extends E>) m.b();
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, size());
                s.h(objArrCopyOf, "copyOf(...)");
                eVar = new k(objArrCopyOf);
            }
            this.builtVector = (a70.f<? extends E>) eVar;
        }
        return eVar;
    }

    @Override // kotlin.collections.h
    public E c(int index) {
        e70.d.a(index, size());
        ((AbstractList) this).modCount++;
        int iT = T();
        if (index >= iT) {
            return (E) Q(this.root, iT, this.rootShift, index - iT);
        }
        d dVar = new d(this.tail[0]);
        Object[] objArr = this.root;
        s.f(objArr);
        Q(P(objArr, this.rootShift, index, dVar), iT, this.rootShift, 0);
        return (E) dVar.getValue();
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        e70.d.a(index, size());
        return (E) f(index)[index & 31];
    }

    public final int h() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return listIterator();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Object[] getRoot() {
        return this.root;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getRootShift() {
        return this.rootShift;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Object[] getTail() {
        return this.tail;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(final Collection<?> elements) {
        s.i(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        return O(new z30.l() { // from class: b70.f
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(g.M(elements, obj));
            }
        });
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        e70.d.a(index, size());
        if (T() > index) {
            d dVar = new d(null);
            Object[] objArr = this.root;
            s.f(objArr);
            V(U(objArr, this.rootShift, index, element, dVar));
            return (E) dVar.getValue();
        }
        Object[] objArrT = t(this.tail);
        if (objArrT != this.tail) {
            ((AbstractList) this).modCount++;
        }
        int i11 = index & 31;
        E e11 = (E) objArrT[i11];
        objArrT[i11] = element;
        W(objArrT);
        return e11;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int index) {
        e70.d.b(index, size());
        return new i(this, index);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractList, java.util.List
    public void add(int index, E element) {
        e70.d.b(index, size());
        if (index == size()) {
            add(element);
            return;
        }
        ((AbstractList) this).modCount++;
        int iT = T();
        if (index >= iT) {
            p(this.root, index - iT, element);
            return;
        }
        d dVar = new d(null);
        Object[] objArr = this.root;
        s.f(objArr);
        p(o(objArr, this.rootShift, index, element, dVar), 0, dVar.getValue());
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection<? extends E> elements) {
        g<E> gVar;
        Collection<? extends E> collection;
        Object[] objArrN;
        Object[][] objArr;
        s.i(elements, "elements");
        e70.d.b(index, size());
        if (index == size()) {
            return addAll(elements);
        }
        if (elements.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i11 = (index >> 5) << 5;
        int size = (((size() - i11) + elements.size()) - 1) / 32;
        if (size == 0) {
            e70.a.a(index >= T());
            int i12 = index & 31;
            int size2 = ((index + elements.size()) - 1) & 31;
            Object[] objArr2 = this.tail;
            Object[] objArrN2 = n.n(objArr2, t(objArr2), size2 + 1, i12, Z());
            g(objArrN2, i12, elements.iterator());
            W(objArrN2);
            this.size = size() + elements.size();
            return true;
        }
        Object[][] objArr3 = new Object[size][];
        int iZ = Z();
        int iA0 = a0(size() + elements.size());
        if (index >= T()) {
            objArrN = x();
            objArr = objArr3;
            gVar = this;
            collection = elements;
            gVar.Y(collection, index, this.tail, iZ, objArr, size, objArrN);
        } else {
            gVar = this;
            collection = elements;
            if (iA0 > iZ) {
                int i13 = iA0 - iZ;
                Object[] objArrV = v(gVar.tail, i13);
                gVar.n(collection, index, i13, objArr3, size, objArrV);
                objArr = objArr3;
                objArrN = objArrV;
            } else {
                int i14 = iZ - iA0;
                objArrN = n.n(gVar.tail, x(), 0, i14, iZ);
                int i15 = 32 - i14;
                Object[] objArrV2 = v(gVar.tail, i15);
                int i16 = size - 1;
                objArr3[i16] = objArrV2;
                gVar.n(collection, index, i15, objArr3, i16, objArrV2);
                collection = collection;
                objArr = objArr3;
                gVar = gVar;
            }
        }
        V(G(gVar.root, i11, objArr));
        W(objArrN);
        gVar.size = size() + collection.size();
        return true;
    }
}
