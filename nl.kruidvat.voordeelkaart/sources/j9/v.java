package j9;

import android.os.Bundle;
import androidx.view.InterfaceC1415v;
import androidx.view.InterfaceC1417x;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelStore;
import com.adyen.threeds2.R;
import i70.h0;
import i70.p0;
import i70.r0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC1837i2;
import kotlin.C1805a2;
import kotlin.C1815d0;
import kotlin.C1823f0;
import kotlin.C1832h1;
import kotlin.C1840j1;
import kotlin.C1841j2;
import kotlin.C1851m0;
import kotlin.C1856n1;
import kotlin.C1871r0;
import kotlin.C1886v1;
import kotlin.C1889w1;
import kotlin.C1892x1;
import kotlin.C1896z;
import kotlin.InterfaceC1846l;
import kotlin.Metadata;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.u0;
import l30.j0;

/* JADX INFO: compiled from: NavControllerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u0000  2\u00020\u0001:\u0002\u0098\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJA\u0010 \u001a\u00020\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b \u0010!J%\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0002¢\u0006\u0004\b%\u0010&J?\u0010*\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u000e\u0010'\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\u0006\u0010(\u001a\u00020\u001e2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u001eH\u0000¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u0004\u0018\u00010\u001e2\u0006\u0010,\u001a\u00020\u001eH\u0000¢\u0006\u0004\b0\u00101JW\u00106\u001a\u00020\u00052\u000e\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t022\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0014\b\u0002\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000504H\u0000¢\u0006\u0004\b6\u00107JE\u0010:\u001a\u00020\u00052\u000e\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t022\u0006\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\u000e2\u0014\b\u0002\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000504H\u0000¢\u0006\u0004\b:\u0010;J#\u0010>\u001a\u00020\u00052\n\u0010=\u001a\u00060<R\u00020\u00022\u0006\u0010(\u001a\u00020\u001eH\u0000¢\u0006\u0004\b>\u0010?J'\u0010B\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020\t2\u000e\u0010A\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0004\bB\u0010CJ9\u0010E\u001a\u00020\u00052\n\u0010=\u001a\u00060<R\u00020\u00022\u0006\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\u000e2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\bE\u0010FJ1\u0010H\u001a\u00020\u00052\n\u0010=\u001a\u00060<R\u00020\u00022\u0006\u0010G\u001a\u00020\u001e2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u001eH\u0000¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u000eH\u0000¢\u0006\u0004\bL\u0010MJ\u001f\u0010P\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u000eH\u0000¢\u0006\u0004\bP\u0010QJ'\u0010R\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000eH\u0000¢\u0006\u0004\bR\u0010SJ'\u0010T\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010O\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000eH\u0000¢\u0006\u0004\bT\u0010UJ)\u0010V\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u000e2\b\b\u0002\u00109\u001a\u00020\u000eH\u0000¢\u0006\u0004\bV\u0010SJ3\u0010X\u001a\u00020\u000e\"\b\b\u0000\u0010W*\u00020\u00012\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010O\u001a\u00020\u000e2\b\b\u0002\u00109\u001a\u00020\u000eH\u0000¢\u0006\u0004\bX\u0010YJ'\u0010Z\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010O\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000eH\u0000¢\u0006\u0004\bZ\u0010UJ9\u0010]\u001a\u00020\u000e2\u0010\u0010[\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003020\u001d2\u0006\u0010\\\u001a\u00020\t2\u0006\u0010O\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000eH\u0000¢\u0006\u0004\b]\u0010^J%\u0010`\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u001e2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b`\u0010aJ1\u0010c\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u001e2\b\b\u0002\u00109\u001a\u00020\u000e2\u000e\b\u0002\u0010b\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0000¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\be\u0010\u001cJ\u0017\u0010f\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020\u0011H\u0000¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\bh\u0010\u001cJ\u000f\u0010i\u001a\u00020\u000eH\u0000¢\u0006\u0004\bi\u0010MJ\u000f\u0010j\u001a\u00020\u0005H\u0000¢\u0006\u0004\bj\u0010kJ\u0015\u0010l\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0000¢\u0006\u0004\bl\u0010mJ'\u0010q\u001a\u00020\u00052\u0006\u0010o\u001a\u00020n2\u000e\u0010p\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0004\bq\u0010rJ\u001f\u0010s\u001a\u00020\u00052\u000e\u0010p\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0004\bs\u0010tJ\u0019\u0010w\u001a\u0004\u0018\u00010\u00192\u0006\u0010v\u001a\u00020uH\u0000¢\u0006\u0004\bw\u0010xJ%\u0010z\u001a\u0004\u0018\u00010\t2\u0006\u0010N\u001a\u00020\u00112\n\b\u0002\u0010y\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\bz\u0010{J5\u0010}\u001a\u0004\u0018\u00010\t2\u0006\u0010@\u001a\u00020\t2\u0006\u0010N\u001a\u00020\u00112\u0006\u0010|\u001a\u00020\u000e2\n\b\u0002\u0010y\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b}\u0010~J\u001a\u0010\u007f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0010\u0010W\u001a\u00020nH\u0000¢\u0006\u0005\bW\u0010\u0081\u0001J$\u0010\u0082\u0001\u001a\u00020\u0019\"\b\b\u0000\u0010W*\u00020\u00012\u0006\u0010\u001a\u001a\u00028\u0000H\u0000¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J>\u0010\u0084\u0001\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J0\u0010\u0086\u0001\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J:\u0010\u0088\u0001\u001a\u00020\u0005\"\b\b\u0000\u0010W*\u00020\u00012\u0006\u0010\u001a\u001a\u00028\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001a\u0010\u008a\u0001\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\"\u0010\u008d\u0001\u001a\u00020\u00052\u000f\u0010\u008c\u0001\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0005\b\u008d\u0001\u0010tJ\u001c\u0010\u0090\u0001\u001a\u00020\u00052\b\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0001¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001c\u0010\u0094\u0001\u001a\u00020\u00052\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001a\u0010\u0096\u0001\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020\u0011H\u0000¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001b\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R.\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R+\u0010§\u0001\u001a\u0004\u0018\u00010n8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010\u0081\u0001\"\u0006\b¥\u0001\u0010¦\u0001R0\u0010¬\u0001\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010\u008b\u0001\"\u0005\b«\u0001\u0010tR6\u0010´\u0001\u001a\u000f\u0012\b\u0012\u00060\u000bj\u0002`\f\u0018\u00010\u00ad\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R%\u0010¹\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\"8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R,\u0010¿\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0º\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001R,\u0010Å\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0À\u00018AX\u0080\u0004¢\u0006\u0010\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001R,\u0010È\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0º\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÆ\u0001\u0010¼\u0001\u001a\u0006\bÇ\u0001\u0010¾\u0001R,\u0010Ë\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0À\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÉ\u0001\u0010Â\u0001\u001a\u0006\bÊ\u0001\u0010Ä\u0001R,\u0010Ñ\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0Ì\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001R-\u0010Õ\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0005\u0012\u00030Ò\u00010Ì\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÓ\u0001\u0010Î\u0001\u001a\u0006\bÔ\u0001\u0010Ð\u0001R.\u0010Ø\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00190Ì\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÖ\u0001\u0010Î\u0001\u001a\u0006\b×\u0001\u0010Ð\u0001R1\u0010Ú\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0Ì\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b*\u0010Î\u0001\u001a\u0006\bÙ\u0001\u0010Ð\u0001R0\u0010à\u0001\u001a\u0005\u0018\u00010\u008e\u00012\n\u0010Û\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001R+\u0010ç\u0001\u001a\u0005\u0018\u00010á\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\be\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0006\bå\u0001\u0010æ\u0001R&\u0010í\u0001\u001a\n\u0012\u0005\u0012\u00030é\u00010è\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\bê\u0001\u0010ë\u0001\u001a\u0005\bì\u0001\u0010mR)\u0010ô\u0001\u001a\u00030î\u00018@@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bf\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R\u001f\u0010ù\u0001\u001a\u00030õ\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bh\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001R)\u0010\u0080\u0002\u001a\u00030ú\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bB\u0010û\u0001\u001a\u0006\bü\u0001\u0010ý\u0001\"\u0006\bþ\u0001\u0010ÿ\u0001R7\u0010\u0082\u0002\u001a\u001b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t02\u0012\b\u0012\u00060<R\u00020\u00020Ì\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bi\u0010Î\u0001\u001a\u0006\b\u0081\u0002\u0010Ð\u0001R7\u0010\u0089\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0005\u0018\u0001048\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0083\u0002\u0010\u0084\u0002\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002\"\u0006\b\u0087\u0002\u0010\u0088\u0002R7\u0010\u008d\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0005\u0018\u0001048\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008a\u0002\u0010\u0084\u0002\u001a\u0006\b\u008b\u0002\u0010\u0086\u0002\"\u0006\b\u008c\u0002\u0010\u0088\u0002R,\u0010\u0090\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e0Ì\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008e\u0002\u0010Î\u0001\u001a\u0006\b\u008f\u0002\u0010Ð\u0001R\u0018\u0010\u0092\u0002\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0091\u0002\u0010wR\u001e\u0010\u0094\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0002\u0010ë\u0001R%\u0010\u0099\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u0095\u00028\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b]\u0010\u0096\u0002\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002R\u0015\u0010\u009d\u0002\u001a\u00030\u009a\u00028F¢\u0006\b\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002R(\u0010o\u001a\u00020n2\u0006\u0010o\u001a\u00020n8A@AX\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u009e\u0002\u0010\u0081\u0001\"\u0006\b\u009f\u0002\u0010¦\u0001R,\u0010 \u0002\u001a\u00030ú\u00012\b\u0010 \u0002\u001a\u00030ú\u00018@@AX\u0080\u000e¢\u0006\u0010\u001a\u0006\b¡\u0002\u0010ý\u0001\"\u0006\b¢\u0002\u0010ÿ\u0001R\u0019\u0010¥\u0002\u001a\u0004\u0018\u00010\t8@X\u0080\u0004¢\u0006\b\u001a\u0006\b£\u0002\u0010¤\u0002R\u0019\u0010¨\u0002\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\b\u001a\u0006\b¦\u0002\u0010§\u0002R\u0019\u0010ª\u0002\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\b\u001a\u0006\b©\u0002\u0010§\u0002¨\u0006«\u0002"}, d2 = {"Lj9/v;", "", "Le9/m0;", "navController", "Lkotlin/Function0;", "Ll30/j0;", "updateOnBackPressedCallbackEnabledCallback", "<init>", "(Le9/m0;Lz30/a;)V", "Le9/j1;", "node", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "", "Z", "(Le9/j1;Landroid/os/Bundle;)Z", "", "id", "Le9/v1;", "navOptions", "Le9/i2$a;", "navigatorExtras", "C0", "(ILandroid/os/Bundle;Le9/v1;Le9/i2$a;)Z", "", "route", "D0", "(Ljava/lang/String;)Z", "", "Le9/d0;", "entries", "B", "(Ljava/util/List;Landroid/os/Bundle;Le9/v1;Le9/i2$a;)Z", "Lkotlin/collections/m;", "Le9/f0;", "backStackState", "Y", "(Lkotlin/collections/m;)Ljava/util/List;", "finalArgs", "backStackEntry", "restoredEntries", "n", "(Le9/j1;Landroid/os/Bundle;Le9/d0;Ljava/util/List;)V", "child", "parent", "c0", "(Le9/d0;Le9/d0;)V", "L0", "(Le9/d0;)Le9/d0;", "Le9/i2;", "navigator", "Lkotlin/Function1;", "handler", "i0", "(Le9/i2;Ljava/util/List;Le9/v1;Le9/i2$a;Lz30/l;)V", "popUpTo", "saveState", "r0", "(Le9/i2;Le9/d0;ZLz30/l;)V", "Le9/m0$b;", "state", "A0", "(Le9/m0$b;Le9/d0;)V", "destination", "arguments", "t", "(Le9/j1;Landroid/os/Bundle;)Le9/d0;", "superCallback", "l0", "(Le9/m0$b;Le9/d0;ZLz30/a;)V", "entry", "d0", "(Le9/m0$b;Le9/d0;Lz30/a;)V", "z0", "(Le9/d0;)V", "m0", "()Z", "destinationId", "inclusive", "n0", "(IZ)Z", "o0", "(IZZ)Z", "p0", "(Ljava/lang/String;ZZ)Z", "s0", "T", "t0", "(Ljava/lang/Object;ZZ)Z", "u0", "popOperations", "foundDestination", "A", "(Ljava/util/List;Le9/j1;ZZ)Z", "onComplete", "q0", "(Le9/d0;Lz30/a;)V", "savedState", "w0", "(Le9/d0;ZLkotlin/collections/m;)V", "p", "r", "(I)Z", "s", "u", "M0", "()V", "y0", "()Ljava/util/List;", "Le9/n1;", "graph", "startDestinationArgs", "I0", "(Le9/n1;Landroid/os/Bundle;)V", "j0", "(Landroid/os/Bundle;)V", "", "deepLink", "I", "([I)Ljava/lang/String;", "matchingDest", m20.a.f49006c, "(ILe9/j1;)Le9/j1;", "searchChildren", "G", "(Le9/j1;IZLe9/j1;)Le9/j1;", "E", "(Ljava/lang/String;)Le9/j1;", "()Le9/n1;", "J", "(Ljava/lang/Object;)Ljava/lang/String;", "f0", "(Le9/j1;Landroid/os/Bundle;Le9/v1;Le9/i2$a;)V", "h0", "(Ljava/lang/String;Le9/v1;Le9/i2$a;)V", "g0", "(Ljava/lang/Object;Le9/v1;Le9/i2$a;)V", "G0", "()Landroid/os/Bundle;", "navState", "B0", "Landroidx/lifecycle/LifecycleOwner;", "owner", "J0", "(Landroidx/lifecycle/LifecycleOwner;)V", "Landroidx/lifecycle/ViewModelStore;", "viewModelStore", "K0", "(Landroidx/lifecycle/ViewModelStore;)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(I)Le9/d0;", "a", "Le9/m0;", "getNavController", "()Le9/m0;", "b", "Lz30/a;", "getUpdateOnBackPressedCallbackEnabledCallback", "()Lz30/a;", "setUpdateOnBackPressedCallbackEnabledCallback", "(Lz30/a;)V", "c", "Le9/n1;", "W", "set_graph$navigation_runtime_release", "(Le9/n1;)V", "_graph", "d", "Landroid/os/Bundle;", "getNavigatorStateToRestore$navigation_runtime_release", "setNavigatorStateToRestore$navigation_runtime_release", "navigatorStateToRestore", "", "e", "[Landroid/os/Bundle;", "getBackStackToRestore$navigation_runtime_release", "()[Landroid/os/Bundle;", "setBackStackToRestore$navigation_runtime_release", "([Landroid/os/Bundle;)V", "backStackToRestore", "f", "Lkotlin/collections/m;", "K", "()Lkotlin/collections/m;", "backQueue", "Li70/b0;", "g", "Li70/b0;", "get_currentBackStack$navigation_runtime_release", "()Li70/b0;", "_currentBackStack", "Li70/p0;", "h", "Li70/p0;", "getCurrentBackStack$navigation_runtime_release", "()Li70/p0;", "currentBackStack", "i", "get_visibleEntries$navigation_runtime_release", "_visibleEntries", "j", "U", "visibleEntries", "", "k", "Ljava/util/Map;", "getChildToParentEntries$navigation_runtime_release", "()Ljava/util/Map;", "childToParentEntries", "Lj9/a;", "l", "getParentToChildCount$navigation_runtime_release", "parentToChildCount", "m", "getBackStackMap$navigation_runtime_release", "backStackMap", "getBackStackStates$navigation_runtime_release", "backStackStates", "value", "o", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner$navigation_runtime_release", "()Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Le9/r0;", "Le9/r0;", "getViewModel$navigation_runtime_release", "()Le9/r0;", "setViewModel$navigation_runtime_release", "(Le9/r0;)V", "viewModel", "", "Le9/m0$c;", "q", "Ljava/util/List;", "getOnDestinationChangedListeners$navigation_runtime_release", "onDestinationChangedListeners", "Landroidx/lifecycle/Lifecycle$State;", "Landroidx/lifecycle/Lifecycle$State;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()Landroidx/lifecycle/Lifecycle$State;", "setHostLifecycleState$navigation_runtime_release", "(Landroidx/lifecycle/Lifecycle$State;)V", "hostLifecycleState", "Landroidx/lifecycle/x;", "Landroidx/lifecycle/x;", "getLifecycleObserver$navigation_runtime_release", "()Landroidx/lifecycle/x;", "lifecycleObserver", "Le9/j2;", "Le9/j2;", "X", "()Le9/j2;", "set_navigatorProvider$navigation_runtime_release", "(Le9/j2;)V", "_navigatorProvider", "getNavigatorState$navigation_runtime_release", "navigatorState", "v", "Lz30/l;", "getAddToBackStackHandler$navigation_runtime_release", "()Lz30/l;", "setAddToBackStackHandler$navigation_runtime_release", "(Lz30/l;)V", "addToBackStackHandler", "w", "getPopFromBackStackHandler$navigation_runtime_release", "setPopFromBackStackHandler$navigation_runtime_release", "popFromBackStackHandler", "x", "getEntrySavedState$navigation_runtime_release", "entrySavedState", "y", "dispatchReentrantCount", "z", "backStackEntriesToDispatch", "Li70/a0;", "Li70/a0;", "V", "()Li70/a0;", "_currentBackStackEntryFlow", "Lj9/h;", "Q", "()Lj9/h;", "navContext", "O", "H0", "navigatorProvider", "R", "setNavigatorProvider$navigation_runtime_release", "N", "()Le9/j1;", "currentDestination", "M", "()Le9/d0;", "currentBackStackEntry", m20.a.f49005b, "previousBackStackEntry", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final i70.a0<C1815d0> _currentBackStackEntryFlow;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C1851m0 navController;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> updateOnBackPressedCallbackEnabledCallback;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private C1856n1 _graph;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Bundle navigatorStateToRestore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Bundle[] backStackToRestore;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final kotlin.collections.m<C1815d0> backQueue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<List<C1815d0>> _currentBackStack;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p0<List<C1815d0>> currentBackStack;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<List<C1815d0>> _visibleEntries;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final p0<List<C1815d0>> visibleEntries;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Map<C1815d0, C1815d0> childToParentEntries;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Map<C1815d0, a> parentToChildCount;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final Map<Integer, String> backStackMap;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final Map<String, kotlin.collections.m<C1823f0>> backStackStates;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private LifecycleOwner lifecycleOwner;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private C1871r0 viewModel;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final List<C1851m0.c> onDestinationChangedListeners;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Lifecycle.State hostLifecycleState;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1417x lifecycleObserver;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private C1841j2 _navigatorProvider;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final Map<AbstractC1837i2<? extends C1840j1>, C1851m0.b> navigatorState;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super C1815d0, j0> addToBackStackHandler;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super C1815d0, j0> popFromBackStackHandler;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Map<C1815d0, Boolean> entrySavedState;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int dispatchReentrantCount;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final List<C1815d0> backStackEntriesToDispatch;

    public v(C1851m0 navController, z30.a<j0> updateOnBackPressedCallbackEnabledCallback) {
        kotlin.jvm.internal.s.i(navController, "navController");
        kotlin.jvm.internal.s.i(updateOnBackPressedCallbackEnabledCallback, "updateOnBackPressedCallbackEnabledCallback");
        this.navController = navController;
        this.updateOnBackPressedCallbackEnabledCallback = updateOnBackPressedCallbackEnabledCallback;
        this.backQueue = new kotlin.collections.m<>();
        i70.b0<List<C1815d0>> b0VarA = r0.a(kotlin.collections.u.n());
        this._currentBackStack = b0VarA;
        this.currentBackStack = i70.i.b(b0VarA);
        i70.b0<List<C1815d0>> b0VarA2 = r0.a(kotlin.collections.u.n());
        this._visibleEntries = b0VarA2;
        this.visibleEntries = i70.i.b(b0VarA2);
        this.childToParentEntries = new LinkedHashMap();
        this.parentToChildCount = new LinkedHashMap();
        this.backStackMap = new LinkedHashMap();
        this.backStackStates = new LinkedHashMap();
        this.onDestinationChangedListeners = new ArrayList();
        this.hostLifecycleState = Lifecycle.State.INITIALIZED;
        this.lifecycleObserver = new InterfaceC1415v() { // from class: j9.m
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
                v.b0(this.f41614a, lifecycleOwner, aVar);
            }
        };
        this._navigatorProvider = new C1841j2();
        this.navigatorState = new LinkedHashMap();
        this.entrySavedState = new LinkedHashMap();
        this.backStackEntriesToDispatch = new ArrayList();
        this._currentBackStackEntryFlow = h0.b(1, 0, h70.a.DROP_OLDEST, 2, null);
    }

    private final boolean B(final List<C1815d0> entries, final Bundle args, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        C1815d0 c1815d0;
        C1840j1 destination;
        ArrayList<List<C1815d0>> arrayList = new ArrayList();
        ArrayList<C1815d0> arrayList2 = new ArrayList();
        for (Object obj : entries) {
            if (!(((C1815d0) obj).getDestination() instanceof C1856n1)) {
                arrayList2.add(obj);
            }
        }
        for (C1815d0 c1815d02 : arrayList2) {
            List list = (List) kotlin.collections.u.G0(arrayList);
            if (kotlin.jvm.internal.s.e((list == null || (c1815d0 = (C1815d0) kotlin.collections.u.E0(list)) == null || (destination = c1815d0.getDestination()) == null) ? null : destination.getNavigatorName(), c1815d02.getDestination().getNavigatorName())) {
                list.add(c1815d02);
            } else {
                arrayList.add(kotlin.collections.u.t(c1815d02));
            }
        }
        final kotlin.jvm.internal.j0 j0Var = new kotlin.jvm.internal.j0();
        for (List<C1815d0> list2 : arrayList) {
            AbstractC1837i2<? extends C1840j1> abstractC1837i2E = this._navigatorProvider.e(((C1815d0) kotlin.collections.u.s0(list2)).getDestination().getNavigatorName());
            final l0 l0Var = new l0();
            i0(abstractC1837i2E, list2, navOptions, navigatorExtras, new z30.l() { // from class: j9.l
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return v.C(j0Var, entries, l0Var, this, args, (C1815d0) obj2);
                }
            });
        }
        return j0Var.f45117a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(kotlin.jvm.internal.j0 j0Var, List list, l0 l0Var, v vVar, Bundle bundle, C1815d0 entry) {
        List<C1815d0> listN;
        kotlin.jvm.internal.s.i(entry, "entry");
        j0Var.f45117a = true;
        int iIndexOf = list.indexOf(entry);
        if (iIndexOf != -1) {
            int i11 = iIndexOf + 1;
            listN = list.subList(l0Var.f45121a, i11);
            l0Var.f45121a = i11;
        } else {
            listN = kotlin.collections.u.n();
        }
        vVar.n(entry.getDestination(), bundle, entry, listN);
        return j0.f45804a;
    }

    private final boolean C0(int id2, Bundle args, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        if (!this.backStackMap.containsKey(Integer.valueOf(id2))) {
            return false;
        }
        final String str = this.backStackMap.get(Integer.valueOf(id2));
        kotlin.collections.u.J(this.backStackMap.values(), new z30.l() { // from class: j9.j
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(v.E0(str, (String) obj));
            }
        });
        return B(Y((kotlin.collections.m) u0.d(this.backStackStates).remove(str)), args, navOptions, navigatorExtras);
    }

    private final boolean D0(String route) {
        C1823f0 c1823f0J;
        int iHashCode = C1840j1.INSTANCE.c(route).hashCode();
        if (this.backStackMap.containsKey(Integer.valueOf(iHashCode))) {
            return C0(iHashCode, null, null, null);
        }
        C1840j1 c1840j1E = E(route);
        if (c1840j1E == null) {
            throw new IllegalStateException(("Restore State failed: route " + route + " cannot be found from the current destination " + N()).toString());
        }
        final String str = this.backStackMap.get(Integer.valueOf(c1840j1E.n()));
        kotlin.collections.u.J(this.backStackMap.values(), new z30.l() { // from class: j9.t
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(v.F0(str, (String) obj));
            }
        });
        kotlin.collections.m<C1823f0> mVar = (kotlin.collections.m) u0.d(this.backStackStates).remove(str);
        C1840j1.b bVarW = c1840j1E.w(route);
        kotlin.jvm.internal.s.f(bVarW);
        if (bVarW.d((mVar == null || (c1823f0J = mVar.j()) == null) ? null : c1823f0J.a())) {
            return B(Y(mVar), null, null, null);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E0(String str, String str2) {
        return kotlin.jvm.internal.s.e(str2, str);
    }

    public static /* synthetic */ C1840j1 F(v vVar, int i11, C1840j1 c1840j1, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            c1840j1 = null;
        }
        return vVar.D(i11, c1840j1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F0(String str, String str2) {
        return kotlin.jvm.internal.s.e(str2, str);
    }

    public static /* synthetic */ C1840j1 H(v vVar, C1840j1 c1840j1, int i11, boolean z11, C1840j1 c1840j12, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            c1840j12 = null;
        }
        return vVar.G(c1840j1, i11, z11, c1840j12);
    }

    private final List<C1815d0> Y(kotlin.collections.m<C1823f0> backStackState) {
        C1840j1 c1840j1O;
        ArrayList arrayList = new ArrayList();
        C1815d0 c1815d0M = this.backQueue.m();
        if (c1815d0M == null || (c1840j1O = c1815d0M.getDestination()) == null) {
            c1840j1O = O();
        }
        if (backStackState != null) {
            C1840j1 c1840j1 = c1840j1O;
            for (C1823f0 c1823f0 : backStackState) {
                C1840j1 c1840j1H = H(this, c1840j1, c1823f0.b(), true, null, 8, null);
                if (c1840j1H == null) {
                    throw new IllegalStateException(("Restore State failed: destination " + C1840j1.INSTANCE.d(Q(), c1823f0.b()) + " cannot be found from the current destination " + c1840j1).toString());
                }
                arrayList.add(c1823f0.d(Q(), c1840j1H, P(), this.viewModel));
                c1840j1 = c1840j1H;
            }
        }
        return arrayList;
    }

    private final boolean Z(C1840j1 node, Bundle args) {
        int iNextIndex;
        C1840j1 destination;
        C1815d0 c1815d0M = M();
        kotlin.collections.m<C1815d0> mVar = this.backQueue;
        ListIterator<C1815d0> listIterator = mVar.listIterator(mVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            if (listIterator.previous().getDestination() == node) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex == -1) {
            return false;
        }
        if (node instanceof C1856n1) {
            List listZ = w60.k.Z(w60.k.R(C1856n1.INSTANCE.b((C1856n1) node), new z30.l() { // from class: j9.k
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Integer.valueOf(v.a0((C1840j1) obj));
                }
            }));
            if (this.backQueue.size() - iNextIndex != listZ.size()) {
                return false;
            }
            kotlin.collections.m<C1815d0> mVar2 = this.backQueue;
            List<C1815d0> listSubList = mVar2.subList(iNextIndex, mVar2.size());
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listSubList, 10));
            Iterator<T> it = listSubList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((C1815d0) it.next()).getDestination().n()));
            }
            if (!kotlin.jvm.internal.s.e(arrayList, listZ)) {
                return false;
            }
        } else if (c1815d0M == null || (destination = c1815d0M.getDestination()) == null || node.n() != destination.n()) {
            return false;
        }
        kotlin.collections.m<C1815d0> mVar3 = new kotlin.collections.m();
        while (kotlin.collections.u.p(this.backQueue) >= iNextIndex) {
            C1815d0 c1815d0 = (C1815d0) kotlin.collections.u.N(this.backQueue);
            L0(c1815d0);
            mVar3.addFirst(new C1815d0(c1815d0, c1815d0.getDestination().d(args)));
        }
        for (C1815d0 c1815d02 : mVar3) {
            C1856n1 parent = c1815d02.getDestination().getParent();
            if (parent != null) {
                c0(c1815d02, L(parent.n()));
            }
            this.backQueue.add(c1815d02);
        }
        for (C1815d0 c1815d03 : mVar3) {
            this._navigatorProvider.e(c1815d03.getDestination().getNavigatorName()).j(c1815d03);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int a0(C1840j1 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(v vVar, LifecycleOwner lifecycleOwner, Lifecycle.a event) {
        kotlin.jvm.internal.s.i(lifecycleOwner, "<unused var>");
        kotlin.jvm.internal.s.i(event, "event");
        vVar.hostLifecycleState = event.c();
        if (vVar._graph != null) {
            Iterator it = kotlin.collections.u.n1(vVar.backQueue).iterator();
            while (it.hasNext()) {
                ((C1815d0) it.next()).k(event);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e0(kotlin.jvm.internal.j0 j0Var, v vVar, C1840j1 c1840j1, Bundle bundle, C1815d0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        j0Var.f45117a = true;
        o(vVar, c1840j1, bundle, it, null, 8, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k0(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    private final void n(C1840j1 node, Bundle finalArgs, C1815d0 backStackEntry, List<C1815d0> restoredEntries) {
        Bundle bundle;
        kotlin.collections.m<C1815d0> mVar;
        C1840j1 destination;
        List<C1815d0> list;
        C1815d0 c1815d0;
        C1856n1 c1856n1;
        C1815d0 c1815d0Previous;
        C1815d0 c1815d0Previous2;
        List<C1815d0> list2 = restoredEntries;
        C1840j1 destination2 = backStackEntry.getDestination();
        if (!(destination2 instanceof InterfaceC1846l)) {
            while (!this.backQueue.isEmpty() && (this.backQueue.last().getDestination() instanceof InterfaceC1846l) && v0(this, this.backQueue.last().getDestination().n(), true, false, 4, null)) {
            }
        }
        kotlin.collections.m mVar2 = new kotlin.collections.m();
        C1815d0 c1815d02 = null;
        if (node instanceof C1856n1) {
            C1840j1 c1840j1 = destination2;
            while (true) {
                kotlin.jvm.internal.s.f(c1840j1);
                C1856n1 parent = c1840j1.getParent();
                if (parent != null) {
                    ListIterator<C1815d0> listIterator = list2.listIterator(list2.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            c1815d0Previous2 = listIterator.previous();
                            if (kotlin.jvm.internal.s.e(c1815d0Previous2.getDestination(), parent)) {
                                break;
                            }
                        } else {
                            c1815d0Previous2 = null;
                            break;
                        }
                    }
                    C1815d0 c1815d0B = c1815d0Previous2;
                    if (c1815d0B == null) {
                        bundle = finalArgs;
                        destination = destination2;
                        c1815d0B = C1815d0.Companion.b(C1815d0.INSTANCE, Q(), parent, bundle, P(), this.viewModel, null, null, 96, null);
                    } else {
                        bundle = finalArgs;
                        destination = destination2;
                    }
                    mVar2.addFirst(c1815d0B);
                    if (this.backQueue.isEmpty() || this.backQueue.last().getDestination() != parent) {
                        c1815d0 = backStackEntry;
                        list = restoredEntries;
                        mVar = mVar2;
                    } else {
                        list = restoredEntries;
                        mVar = mVar2;
                        c1815d0 = backStackEntry;
                        x0(this, this.backQueue.last(), false, null, 6, null);
                    }
                } else {
                    bundle = finalArgs;
                    mVar = mVar2;
                    destination = destination2;
                    list = list2;
                    c1815d0 = backStackEntry;
                }
                if (parent == null || parent == node) {
                    break;
                }
                list2 = list;
                c1840j1 = parent;
                mVar2 = mVar;
                destination2 = destination;
            }
        } else {
            bundle = finalArgs;
            mVar = mVar2;
            destination = destination2;
            list = list2;
            c1815d0 = backStackEntry;
        }
        C1840j1 destination3 = mVar.isEmpty() ? destination : ((C1815d0) mVar.first()).getDestination();
        while (destination3 != null && D(destination3.n(), destination3) != destination3) {
            C1856n1 parent2 = destination3.getParent();
            if (parent2 != null) {
                Bundle bundle2 = (bundle == null || !ba.b.x(ba.b.a(bundle))) ? bundle : null;
                ListIterator<C1815d0> listIterator2 = list.listIterator(list.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        c1815d0Previous = listIterator2.previous();
                        if (kotlin.jvm.internal.s.e(c1815d0Previous.getDestination(), parent2)) {
                            break;
                        }
                    } else {
                        c1815d0Previous = null;
                        break;
                    }
                }
                C1815d0 c1815d0B2 = c1815d0Previous;
                if (c1815d0B2 == null) {
                    c1856n1 = parent2;
                    c1815d0B2 = C1815d0.Companion.b(C1815d0.INSTANCE, Q(), c1856n1, parent2.d(bundle2), P(), this.viewModel, null, null, 96, null);
                } else {
                    c1856n1 = parent2;
                }
                mVar.addFirst(c1815d0B2);
            } else {
                c1856n1 = parent2;
            }
            destination3 = c1856n1;
        }
        if (!mVar.isEmpty()) {
            destination = ((C1815d0) mVar.first()).getDestination();
        }
        while (!this.backQueue.isEmpty() && (this.backQueue.last().getDestination() instanceof C1856n1)) {
            C1840j1 destination4 = this.backQueue.last().getDestination();
            kotlin.jvm.internal.s.g(destination4, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((C1856n1) destination4).O().e(destination.n()) != null) {
                break;
            } else {
                x0(this, this.backQueue.last(), false, null, 6, null);
            }
        }
        C1815d0 c1815d0J = this.backQueue.j();
        if (c1815d0J == null) {
            c1815d0J = (C1815d0) mVar.j();
        }
        if (!kotlin.jvm.internal.s.e(c1815d0J != null ? c1815d0J.getDestination() : null, this._graph)) {
            ListIterator<C1815d0> listIterator3 = list.listIterator(list.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    break;
                }
                C1815d0 c1815d0Previous3 = listIterator3.previous();
                C1840j1 destination5 = c1815d0Previous3.getDestination();
                C1856n1 c1856n12 = this._graph;
                kotlin.jvm.internal.s.f(c1856n12);
                if (kotlin.jvm.internal.s.e(destination5, c1856n12)) {
                    c1815d02 = c1815d0Previous3;
                    break;
                }
            }
            C1815d0 c1815d0B3 = c1815d02;
            if (c1815d0B3 == null) {
                C1815d0.Companion companion = C1815d0.INSTANCE;
                h hVarQ = Q();
                C1856n1 c1856n13 = this._graph;
                kotlin.jvm.internal.s.f(c1856n13);
                C1856n1 c1856n14 = this._graph;
                kotlin.jvm.internal.s.f(c1856n14);
                c1815d0B3 = C1815d0.Companion.b(companion, hVarQ, c1856n13, c1856n14.d(bundle), P(), this.viewModel, null, null, 96, null);
            }
            mVar.addFirst(c1815d0B3);
        }
        for (C1815d0 c1815d03 : mVar) {
            C1851m0.b bVar = this.navigatorState.get(this._navigatorProvider.e(c1815d03.getDestination().getNavigatorName()));
            if (bVar == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + node.getNavigatorName() + " should already be created").toString());
            }
            bVar.q(c1815d03);
        }
        this.backQueue.addAll(mVar);
        this.backQueue.add(c1815d0);
        for (C1815d0 c1815d04 : kotlin.collections.u.Q0(mVar, c1815d0)) {
            C1856n1 parent3 = c1815d04.getDestination().getParent();
            if (parent3 != null) {
                c0(c1815d04, L(parent3.n()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void o(v vVar, C1840j1 c1840j1, Bundle bundle, C1815d0 c1815d0, List list, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            list = kotlin.collections.u.n();
        }
        vVar.n(c1840j1, bundle, c1815d0, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(C1889w1 navOptions) {
        kotlin.jvm.internal.s.i(navOptions, "$this$navOptions");
        navOptions.g(true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(kotlin.jvm.internal.j0 j0Var, kotlin.jvm.internal.j0 j0Var2, v vVar, boolean z11, kotlin.collections.m mVar, C1815d0 entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        j0Var.f45117a = true;
        j0Var2.f45117a = true;
        vVar.w0(entry, z11, mVar);
        return j0.f45804a;
    }

    public static /* synthetic */ boolean v0(v vVar, int i11, boolean z11, boolean z12, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z12 = false;
        }
        return vVar.s0(i11, z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1840j1 w(C1840j1 destination) {
        kotlin.jvm.internal.s.i(destination, "destination");
        C1856n1 parent = destination.getParent();
        if (parent == null || parent.Q() != destination.n()) {
            return null;
        }
        return destination.getParent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(v vVar, C1840j1 destination) {
        kotlin.jvm.internal.s.i(destination, "destination");
        return !vVar.backStackMap.containsKey(Integer.valueOf(destination.n()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void x0(v vVar, C1815d0 c1815d0, boolean z11, kotlin.collections.m mVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            mVar = new kotlin.collections.m();
        }
        vVar.w0(c1815d0, z11, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1840j1 y(C1840j1 destination) {
        kotlin.jvm.internal.s.i(destination, "destination");
        C1856n1 parent = destination.getParent();
        if (parent == null || parent.Q() != destination.n()) {
            return null;
        }
        return destination.getParent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(v vVar, C1840j1 destination) {
        kotlin.jvm.internal.s.i(destination, "destination");
        return !vVar.backStackMap.containsKey(Integer.valueOf(destination.n()));
    }

    public final boolean A(List<? extends AbstractC1837i2<?>> popOperations, C1840j1 foundDestination, boolean inclusive, boolean saveState) {
        final v vVar;
        final boolean z11;
        kotlin.jvm.internal.s.i(popOperations, "popOperations");
        kotlin.jvm.internal.s.i(foundDestination, "foundDestination");
        final kotlin.jvm.internal.j0 j0Var = new kotlin.jvm.internal.j0();
        final kotlin.collections.m<C1823f0> mVar = new kotlin.collections.m<>();
        Iterator<? extends AbstractC1837i2<?>> it = popOperations.iterator();
        while (true) {
            if (!it.hasNext()) {
                vVar = this;
                z11 = saveState;
                break;
            }
            AbstractC1837i2<? extends C1840j1> abstractC1837i2 = (AbstractC1837i2) it.next();
            final kotlin.jvm.internal.j0 j0Var2 = new kotlin.jvm.internal.j0();
            vVar = this;
            z11 = saveState;
            r0(abstractC1837i2, this.backQueue.last(), z11, new z30.l() { // from class: j9.o
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return v.v(j0Var2, j0Var, vVar, z11, mVar, (C1815d0) obj);
                }
            });
            if (!j0Var2.f45117a) {
                break;
            }
            saveState = z11;
        }
        if (z11) {
            if (!inclusive) {
                for (C1840j1 c1840j1 : w60.k.X(w60.k.n(foundDestination, new z30.l() { // from class: j9.p
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return v.w((C1840j1) obj);
                    }
                }), new z30.l() { // from class: j9.q
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(v.x(this.f41620a, (C1840j1) obj));
                    }
                })) {
                    Map<Integer, String> map = vVar.backStackMap;
                    Integer numValueOf = Integer.valueOf(c1840j1.n());
                    C1823f0 c1823f0J = mVar.j();
                    map.put(numValueOf, c1823f0J != null ? c1823f0J.c() : null);
                }
            }
            if (!mVar.isEmpty()) {
                C1823f0 c1823f0First = mVar.first();
                Iterator it2 = w60.k.X(w60.k.n(F(this, c1823f0First.b(), null, 2, null), new z30.l() { // from class: j9.r
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return v.y((C1840j1) obj);
                    }
                }), new z30.l() { // from class: j9.s
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(v.z(this.f41621a, (C1840j1) obj));
                    }
                }).iterator();
                while (it2.hasNext()) {
                    vVar.backStackMap.put(Integer.valueOf(((C1840j1) it2.next()).n()), c1823f0First.c());
                }
                if (vVar.backStackMap.values().contains(c1823f0First.c())) {
                    vVar.backStackStates.put(c1823f0First.c(), mVar);
                }
            }
        }
        vVar.updateOnBackPressedCallbackEnabledCallback.invoke();
        return j0Var.f45117a;
    }

    public final void A0(C1851m0.b state, C1815d0 backStackEntry) {
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(backStackEntry, "backStackEntry");
        AbstractC1837i2 abstractC1837i2E = this._navigatorProvider.e(backStackEntry.getDestination().getNavigatorName());
        if (!kotlin.jvm.internal.s.e(abstractC1837i2E, state.r())) {
            C1851m0.b bVar = this.navigatorState.get(abstractC1837i2E);
            if (bVar != null) {
                bVar.l(backStackEntry);
                return;
            }
            throw new IllegalStateException(("NavigatorBackStack for " + backStackEntry.getDestination().getNavigatorName() + " should already be created").toString());
        }
        z30.l<? super C1815d0, j0> lVar = this.addToBackStackHandler;
        if (lVar != null) {
            lVar.invoke(backStackEntry);
            state.q(backStackEntry);
            return;
        }
        b.INSTANCE.a("NavController", "Ignoring add of destination " + backStackEntry.getDestination() + " outside of the call to navigate(). ");
    }

    public final void B0(Bundle navState) {
        if (navState == null) {
            return;
        }
        Bundle bundleA = ba.b.a(navState);
        this.navigatorStateToRestore = ba.b.b(bundleA, "android-support-nav:controller:navigatorState") ? ba.b.q(bundleA, "android-support-nav:controller:navigatorState") : null;
        int i11 = 0;
        this.backStackToRestore = ba.b.b(bundleA, "android-support-nav:controller:backStack") ? (Bundle[]) ba.b.r(bundleA, "android-support-nav:controller:backStack").toArray(new Bundle[0]) : null;
        this.backStackStates.clear();
        if (ba.b.b(bundleA, "android-support-nav:controller:backStackDestIds") && ba.b.b(bundleA, "android-support-nav:controller:backStackIds")) {
            int[] iArrM = ba.b.m(bundleA, "android-support-nav:controller:backStackDestIds");
            List<String> listV = ba.b.v(bundleA, "android-support-nav:controller:backStackIds");
            int length = iArrM.length;
            int i12 = 0;
            while (i11 < length) {
                int i13 = i12 + 1;
                this.backStackMap.put(Integer.valueOf(iArrM[i11]), !kotlin.jvm.internal.s.e(listV.get(i12), "") ? listV.get(i12) : null);
                i11++;
                i12 = i13;
            }
        }
        if (ba.b.b(bundleA, "android-support-nav:controller:backStackStates")) {
            for (String str : ba.b.v(bundleA, "android-support-nav:controller:backStackStates")) {
                if (ba.b.b(bundleA, "android-support-nav:controller:backStackStates:" + str)) {
                    List<Bundle> listR = ba.b.r(bundleA, "android-support-nav:controller:backStackStates:" + str);
                    Map<String, kotlin.collections.m<C1823f0>> map = this.backStackStates;
                    kotlin.collections.m<C1823f0> mVar = new kotlin.collections.m<>(listR.size());
                    Iterator<Bundle> it = listR.iterator();
                    while (it.hasNext()) {
                        mVar.add(new C1823f0(it.next()));
                    }
                    map.put(str, mVar);
                }
            }
        }
    }

    public final C1840j1 D(int destinationId, C1840j1 matchingDest) {
        C1840j1 destination;
        C1856n1 c1856n1 = this._graph;
        if (c1856n1 == null) {
            return null;
        }
        kotlin.jvm.internal.s.f(c1856n1);
        if (c1856n1.n() == destinationId) {
            if (matchingDest == null) {
                return this._graph;
            }
            if (kotlin.jvm.internal.s.e(this._graph, matchingDest) && matchingDest.getParent() == null) {
                return this._graph;
            }
        }
        C1815d0 c1815d0M = this.backQueue.m();
        if (c1815d0M == null || (destination = c1815d0M.getDestination()) == null) {
            destination = this._graph;
            kotlin.jvm.internal.s.f(destination);
        }
        return G(destination, destinationId, false, matchingDest);
    }

    public final C1840j1 E(String route) {
        kotlin.jvm.internal.s.i(route, "route");
        C1856n1 c1856n1 = this._graph;
        if (c1856n1 == null) {
            return null;
        }
        kotlin.jvm.internal.s.f(c1856n1);
        if (!kotlin.jvm.internal.s.e(c1856n1.r(), route)) {
            C1856n1 c1856n12 = this._graph;
            kotlin.jvm.internal.s.f(c1856n12);
            if (c1856n12.w(route) == null) {
                return T().L(route);
            }
        }
        return this._graph;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [e9.j1, e9.n1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [e9.n1, java.lang.Object] */
    public final C1840j1 G(C1840j1 destination, int destinationId, boolean searchChildren, C1840j1 matchingDest) {
        kotlin.jvm.internal.s.i(destination, "destination");
        if (destination.n() == destinationId && (matchingDest == null || (kotlin.jvm.internal.s.e(destination, matchingDest) && kotlin.jvm.internal.s.e(destination.getParent(), matchingDest.getParent())))) {
            return destination;
        }
        ?? parent = destination instanceof C1856n1 ? (C1856n1) destination : 0;
        if (parent == 0) {
            parent = destination.getParent();
            kotlin.jvm.internal.s.f(parent);
        }
        return parent.N(destinationId, parent, searchChildren, matchingDest);
    }

    public final Bundle G0() {
        l30.s[] sVarArr;
        Bundle bundleB;
        l30.s[] sVarArr2;
        l30.s[] sVarArr3;
        l30.s[] sVarArr4;
        l30.s[] sVarArr5;
        ArrayList arrayList = new ArrayList();
        Map mapI = kotlin.collections.r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new l30.s[0];
        } else {
            ArrayList arrayList2 = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList2.add(l30.z.a((String) entry.getKey(), entry.getValue()));
            }
            sVarArr = (l30.s[]) arrayList2.toArray(new l30.s[0]);
        }
        Bundle bundleB2 = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        ba.i.a(bundleB2);
        for (Map.Entry<String, AbstractC1837i2<? extends C1840j1>> entry2 : this._navigatorProvider.f().entrySet()) {
            String key = entry2.getKey();
            Bundle bundleM = entry2.getValue().m();
            if (bundleM != null) {
                arrayList.add(key);
                ba.i.p(ba.i.a(bundleB2), key, bundleM);
            }
        }
        if (arrayList.isEmpty()) {
            bundleB = null;
        } else {
            Map mapI2 = kotlin.collections.r0.i();
            if (mapI2.isEmpty()) {
                sVarArr5 = new l30.s[0];
            } else {
                ArrayList arrayList3 = new ArrayList(mapI2.size());
                for (Map.Entry entry3 : mapI2.entrySet()) {
                    arrayList3.add(l30.z.a((String) entry3.getKey(), entry3.getValue()));
                }
                sVarArr5 = (l30.s[]) arrayList3.toArray(new l30.s[0]);
            }
            bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr5, sVarArr5.length));
            Bundle bundleA = ba.i.a(bundleB);
            ba.i.t(ba.i.a(bundleB2), "android-support-nav:controller:navigatorState:names", arrayList);
            ba.i.p(bundleA, "android-support-nav:controller:navigatorState", bundleB2);
        }
        if (!this.backQueue.isEmpty()) {
            if (bundleB == null) {
                Map mapI3 = kotlin.collections.r0.i();
                if (mapI3.isEmpty()) {
                    sVarArr4 = new l30.s[0];
                } else {
                    ArrayList arrayList4 = new ArrayList(mapI3.size());
                    for (Map.Entry entry4 : mapI3.entrySet()) {
                        arrayList4.add(l30.z.a((String) entry4.getKey(), entry4.getValue()));
                    }
                    sVarArr4 = (l30.s[]) arrayList4.toArray(new l30.s[0]);
                }
                bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr4, sVarArr4.length));
                ba.i.a(bundleB);
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator<C1815d0> it = this.backQueue.iterator();
            while (it.hasNext()) {
                arrayList5.add(new C1823f0(it.next()).f());
            }
            ba.i.q(ba.i.a(bundleB), "android-support-nav:controller:backStack", arrayList5);
        }
        if (!this.backStackMap.isEmpty()) {
            if (bundleB == null) {
                Map mapI4 = kotlin.collections.r0.i();
                if (mapI4.isEmpty()) {
                    sVarArr3 = new l30.s[0];
                } else {
                    ArrayList arrayList6 = new ArrayList(mapI4.size());
                    for (Map.Entry entry5 : mapI4.entrySet()) {
                        arrayList6.add(l30.z.a((String) entry5.getKey(), entry5.getValue()));
                    }
                    sVarArr3 = (l30.s[]) arrayList6.toArray(new l30.s[0]);
                }
                bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr3, sVarArr3.length));
                ba.i.a(bundleB);
            }
            int[] iArr = new int[this.backStackMap.size()];
            ArrayList arrayList7 = new ArrayList();
            int i11 = 0;
            for (Map.Entry<Integer, String> entry6 : this.backStackMap.entrySet()) {
                int iIntValue = entry6.getKey().intValue();
                String value = entry6.getValue();
                int i12 = i11 + 1;
                iArr[i11] = iIntValue;
                if (value == null) {
                    value = "";
                }
                arrayList7.add(value);
                i11 = i12;
            }
            Bundle bundleA2 = ba.i.a(bundleB);
            ba.i.j(bundleA2, "android-support-nav:controller:backStackDestIds", iArr);
            ba.i.t(bundleA2, "android-support-nav:controller:backStackIds", arrayList7);
        }
        if (!this.backStackStates.isEmpty()) {
            if (bundleB == null) {
                Map mapI5 = kotlin.collections.r0.i();
                if (mapI5.isEmpty()) {
                    sVarArr2 = new l30.s[0];
                } else {
                    ArrayList arrayList8 = new ArrayList(mapI5.size());
                    for (Map.Entry entry7 : mapI5.entrySet()) {
                        arrayList8.add(l30.z.a((String) entry7.getKey(), entry7.getValue()));
                    }
                    sVarArr2 = (l30.s[]) arrayList8.toArray(new l30.s[0]);
                }
                bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr2, sVarArr2.length));
                ba.i.a(bundleB);
            }
            ArrayList arrayList9 = new ArrayList();
            for (Map.Entry<String, kotlin.collections.m<C1823f0>> entry8 : this.backStackStates.entrySet()) {
                String key2 = entry8.getKey();
                kotlin.collections.m<C1823f0> value2 = entry8.getValue();
                arrayList9.add(key2);
                ArrayList arrayList10 = new ArrayList();
                Iterator<C1823f0> it2 = value2.iterator();
                while (it2.hasNext()) {
                    arrayList10.add(it2.next().f());
                }
                ba.i.q(ba.i.a(bundleB), "android-support-nav:controller:backStackStates:" + key2, arrayList10);
            }
            ba.i.t(ba.i.a(bundleB), "android-support-nav:controller:backStackStates", arrayList9);
        }
        return bundleB;
    }

    public final void H0(C1856n1 graph) {
        kotlin.jvm.internal.s.i(graph, "graph");
        I0(graph, null);
    }

    public final String I(int[] deepLink) {
        C1856n1 c1856n1;
        kotlin.jvm.internal.s.i(deepLink, "deepLink");
        C1856n1 c1856n12 = this._graph;
        int length = deepLink.length;
        int i11 = 0;
        while (true) {
            C1840j1 c1840j1K = null;
            if (i11 >= length) {
                return null;
            }
            int i12 = deepLink[i11];
            if (i11 == 0) {
                C1856n1 c1856n13 = this._graph;
                kotlin.jvm.internal.s.f(c1856n13);
                if (c1856n13.n() == i12) {
                    c1840j1K = this._graph;
                }
            } else {
                kotlin.jvm.internal.s.f(c1856n12);
                c1840j1K = c1856n12.K(i12);
            }
            if (c1840j1K == null) {
                return C1840j1.INSTANCE.d(Q(), i12);
            }
            if (i11 != deepLink.length - 1 && (c1840j1K instanceof C1856n1)) {
                while (true) {
                    c1856n1 = (C1856n1) c1840j1K;
                    kotlin.jvm.internal.s.f(c1856n1);
                    if (!(c1856n1.K(c1856n1.Q()) instanceof C1856n1)) {
                        break;
                    }
                    c1840j1K = c1856n1.K(c1856n1.Q());
                }
                c1856n12 = c1856n1;
            }
            i11++;
        }
    }

    public final void I0(C1856n1 graph, Bundle startDestinationArgs) {
        v vVar;
        kotlin.jvm.internal.s.i(graph, "graph");
        if (!this.backQueue.isEmpty() && P() == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
        }
        if (!kotlin.jvm.internal.s.e(this._graph, graph)) {
            C1856n1 c1856n1 = this._graph;
            if (c1856n1 != null) {
                for (Integer num : new ArrayList(this.backStackMap.keySet())) {
                    kotlin.jvm.internal.s.f(num);
                    r(num.intValue());
                }
                vVar = this;
                v0(vVar, c1856n1.n(), true, false, 4, null);
            } else {
                vVar = this;
            }
            vVar._graph = graph;
            j0(startDestinationArgs);
            return;
        }
        int iQ = graph.O().q();
        for (int i11 = 0; i11 < iQ; i11++) {
            C1840j1 c1840j1R = graph.O().r(i11);
            C1856n1 c1856n12 = this._graph;
            kotlin.jvm.internal.s.f(c1856n12);
            int iM = c1856n12.O().m(i11);
            C1856n1 c1856n13 = this._graph;
            kotlin.jvm.internal.s.f(c1856n13);
            c1856n13.O().p(iM, c1840j1R);
        }
        for (C1815d0 c1815d0 : this.backQueue) {
            List<C1840j1> listT = kotlin.collections.u.T(w60.k.Z(C1840j1.INSTANCE.e(c1815d0.getDestination())));
            C1840j1 c1840j1K = this._graph;
            kotlin.jvm.internal.s.f(c1840j1K);
            for (C1840j1 c1840j1 : listT) {
                if (!kotlin.jvm.internal.s.e(c1840j1, this._graph) || !kotlin.jvm.internal.s.e(c1840j1K, graph)) {
                    if (c1840j1K instanceof C1856n1) {
                        c1840j1K = ((C1856n1) c1840j1K).K(c1840j1.n());
                        kotlin.jvm.internal.s.f(c1840j1K);
                    }
                }
            }
            c1815d0.n(c1840j1K);
        }
    }

    public final <T> String J(T route) {
        kotlin.jvm.internal.s.i(route, "route");
        C1840j1 c1840j1H = H(this, O(), k9.r.j(s70.q.b(o0.c(route.getClass()))), true, null, 8, null);
        if (c1840j1H == null) {
            throw new IllegalArgumentException(("Destination with route " + o0.c(route.getClass()).u() + " cannot be found in navigation graph " + this._graph).toString());
        }
        Map<String, C1896z> mapJ = c1840j1H.j();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.r0.e(mapJ.size()));
        Iterator<T> it = mapJ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((C1896z) entry.getValue()).a());
        }
        return k9.r.r(route, linkedHashMap);
    }

    public final void J0(LifecycleOwner owner) {
        Lifecycle lifecycle;
        kotlin.jvm.internal.s.i(owner, "owner");
        if (kotlin.jvm.internal.s.e(owner, this.lifecycleOwner)) {
            return;
        }
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.d(this.lifecycleObserver);
        }
        this.lifecycleOwner = owner;
        owner.getLifecycle().a(this.lifecycleObserver);
    }

    public final kotlin.collections.m<C1815d0> K() {
        return this.backQueue;
    }

    public final void K0(ViewModelStore viewModelStore) {
        kotlin.jvm.internal.s.i(viewModelStore, "viewModelStore");
        C1871r0 c1871r0 = this.viewModel;
        C1871r0.Companion aVar = C1871r0.INSTANCE;
        if (kotlin.jvm.internal.s.e(c1871r0, aVar.a(viewModelStore))) {
            return;
        }
        if (!this.backQueue.isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call");
        }
        this.viewModel = aVar.a(viewModelStore);
    }

    public final C1815d0 L(int destinationId) {
        C1815d0 c1815d0Previous;
        kotlin.collections.m<C1815d0> mVar = this.backQueue;
        ListIterator<C1815d0> listIterator = mVar.listIterator(mVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                c1815d0Previous = null;
                break;
            }
            c1815d0Previous = listIterator.previous();
            if (c1815d0Previous.getDestination().n() == destinationId) {
                break;
            }
        }
        C1815d0 c1815d0 = c1815d0Previous;
        if (c1815d0 != null) {
            return c1815d0;
        }
        throw new IllegalArgumentException(("No destination with ID " + destinationId + " is on the NavController's back stack. The current destination is " + N()).toString());
    }

    public final C1815d0 L0(C1815d0 child) {
        kotlin.jvm.internal.s.i(child, "child");
        C1815d0 c1815d0Remove = this.childToParentEntries.remove(child);
        if (c1815d0Remove == null) {
            return null;
        }
        a aVar = this.parentToChildCount.get(c1815d0Remove);
        Integer numValueOf = aVar != null ? Integer.valueOf(aVar.a()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            C1851m0.b bVar = this.navigatorState.get(this._navigatorProvider.e(c1815d0Remove.getDestination().getNavigatorName()));
            if (bVar != null) {
                bVar.f(c1815d0Remove);
            }
            this.parentToChildCount.remove(c1815d0Remove);
        }
        return c1815d0Remove;
    }

    public final C1815d0 M() {
        return this.backQueue.m();
    }

    public final void M0() {
        a aVar;
        p0<Set<C1815d0>> p0VarD;
        Set<C1815d0> value;
        List<C1815d0> listN1 = kotlin.collections.u.n1(this.backQueue);
        if (listN1.isEmpty()) {
            return;
        }
        List listT = kotlin.collections.u.t(((C1815d0) kotlin.collections.u.E0(listN1)).getDestination());
        ArrayList arrayList = new ArrayList();
        if (kotlin.collections.u.E0(listT) instanceof InterfaceC1846l) {
            Iterator it = kotlin.collections.u.R0(listN1).iterator();
            while (it.hasNext()) {
                C1840j1 destination = ((C1815d0) it.next()).getDestination();
                arrayList.add(destination);
                if (!(destination instanceof InterfaceC1846l) && !(destination instanceof C1856n1)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (C1815d0 c1815d0 : kotlin.collections.u.R0(listN1)) {
            Lifecycle.State stateH = c1815d0.h();
            C1840j1 destination2 = c1815d0.getDestination();
            C1840j1 c1840j1 = (C1840j1) kotlin.collections.u.u0(listT);
            if (c1840j1 != null && c1840j1.n() == destination2.n()) {
                Lifecycle.State state = Lifecycle.State.RESUMED;
                if (stateH != state) {
                    C1851m0.b bVar = this.navigatorState.get(get_navigatorProvider().e(c1815d0.getDestination().getNavigatorName()));
                    if (kotlin.jvm.internal.s.e((bVar == null || (p0VarD = bVar.d()) == null || (value = p0VarD.getValue()) == null) ? null : Boolean.valueOf(value.contains(c1815d0)), Boolean.TRUE) || ((aVar = this.parentToChildCount.get(c1815d0)) != null && aVar.b() == 0)) {
                        map.put(c1815d0, Lifecycle.State.STARTED);
                    } else {
                        map.put(c1815d0, state);
                    }
                }
                C1840j1 c1840j12 = (C1840j1) kotlin.collections.u.u0(arrayList);
                if (c1840j12 != null && c1840j12.n() == destination2.n()) {
                    kotlin.collections.u.L(arrayList);
                }
                kotlin.collections.u.L(listT);
                C1856n1 parent = destination2.getParent();
                if (parent != null) {
                    listT.add(parent);
                }
            } else if (arrayList.isEmpty() || destination2.n() != ((C1840j1) kotlin.collections.u.s0(arrayList)).n()) {
                c1815d0.p(Lifecycle.State.CREATED);
            } else {
                C1840j1 c1840j13 = (C1840j1) kotlin.collections.u.L(arrayList);
                if (stateH == Lifecycle.State.RESUMED) {
                    c1815d0.p(Lifecycle.State.STARTED);
                } else {
                    Lifecycle.State state2 = Lifecycle.State.STARTED;
                    if (stateH != state2) {
                        map.put(c1815d0, state2);
                    }
                }
                C1856n1 parent2 = c1840j13.getParent();
                if (parent2 != null && !arrayList.contains(parent2)) {
                    arrayList.add(parent2);
                }
            }
        }
        for (C1815d0 c1815d02 : listN1) {
            Lifecycle.State state3 = (Lifecycle.State) map.get(c1815d02);
            if (state3 != null) {
                c1815d02.p(state3);
            } else {
                c1815d02.q();
            }
        }
    }

    public final C1840j1 N() {
        C1815d0 c1815d0M = M();
        if (c1815d0M != null) {
            return c1815d0M.getDestination();
        }
        return null;
    }

    public final C1856n1 O() {
        C1856n1 c1856n1 = this._graph;
        if (c1856n1 == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        kotlin.jvm.internal.s.g(c1856n1, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return c1856n1;
    }

    public final Lifecycle.State P() {
        return this.lifecycleOwner == null ? Lifecycle.State.CREATED : this.hostLifecycleState;
    }

    public final h Q() {
        return this.navController.getNavContext();
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final C1841j2 get_navigatorProvider() {
        return this._navigatorProvider;
    }

    public final C1815d0 S() {
        Object next;
        Iterator it = kotlin.collections.u.R0(this.backQueue).iterator();
        if (it.hasNext()) {
            it.next();
        }
        Iterator it2 = w60.k.g(it).iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (!(((C1815d0) next).getDestination() instanceof C1856n1)) {
                break;
            }
        }
        return (C1815d0) next;
    }

    public final C1856n1 T() {
        C1840j1 destination;
        C1815d0 c1815d0M = this.backQueue.m();
        if (c1815d0M == null || (destination = c1815d0M.getDestination()) == null) {
            destination = this._graph;
            kotlin.jvm.internal.s.f(destination);
        }
        C1856n1 c1856n1 = destination instanceof C1856n1 ? (C1856n1) destination : null;
        if (c1856n1 != null) {
            return c1856n1;
        }
        C1856n1 parent = destination.getParent();
        kotlin.jvm.internal.s.f(parent);
        return parent;
    }

    public final p0<List<C1815d0>> U() {
        return this.visibleEntries;
    }

    public final i70.a0<C1815d0> V() {
        return this._currentBackStackEntryFlow;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final C1856n1 get_graph() {
        return this._graph;
    }

    public final C1841j2 X() {
        return this._navigatorProvider;
    }

    public final void c0(C1815d0 child, C1815d0 parent) {
        kotlin.jvm.internal.s.i(child, "child");
        kotlin.jvm.internal.s.i(parent, "parent");
        this.childToParentEntries.put(child, parent);
        if (this.parentToChildCount.get(parent) == null) {
            this.parentToChildCount.put(parent, new a(0));
        }
        a aVar = this.parentToChildCount.get(parent);
        kotlin.jvm.internal.s.f(aVar);
        aVar.c();
    }

    public final void d0(C1851m0.b state, C1815d0 entry, z30.a<j0> superCallback) {
        C1871r0 c1871r0;
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(entry, "entry");
        kotlin.jvm.internal.s.i(superCallback, "superCallback");
        boolean zE = kotlin.jvm.internal.s.e(this.entrySavedState.get(entry), Boolean.TRUE);
        superCallback.invoke();
        this.entrySavedState.remove(entry);
        if (this.backQueue.contains(entry)) {
            if (state.getIsNavigating()) {
                return;
            }
            M0();
            this._currentBackStack.a(kotlin.collections.u.n1(this.backQueue));
            this._visibleEntries.a(y0());
            return;
        }
        L0(entry);
        if (entry.getLifecycle().getState().b(Lifecycle.State.CREATED)) {
            entry.p(Lifecycle.State.DESTROYED);
        }
        kotlin.collections.m<C1815d0> mVar = this.backQueue;
        if (mVar == null || !mVar.isEmpty()) {
            Iterator<C1815d0> it = mVar.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.s.e(it.next().getId(), entry.getId())) {
                    break;
                }
            }
            if (!zE && (c1871r0 = this.viewModel) != null) {
                c1871r0.t(entry.getId());
            }
        } else if (!zE) {
            c1871r0.t(entry.getId());
        }
        M0();
        this._visibleEntries.a(y0());
    }

    public final void f0(final C1840j1 node, Bundle args, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        boolean z11;
        boolean z12;
        boolean zS0;
        kotlin.jvm.internal.s.i(node, "node");
        Iterator<T> it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            ((C1851m0.b) it.next()).n(true);
        }
        final kotlin.jvm.internal.j0 j0Var = new kotlin.jvm.internal.j0();
        if (navOptions == null) {
            z11 = false;
        } else {
            if (navOptions.getPopUpToRoute() != null) {
                String popUpToRoute = navOptions.getPopUpToRoute();
                kotlin.jvm.internal.s.f(popUpToRoute);
                zS0 = u0(popUpToRoute, navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
            } else if (navOptions.g() != null) {
                g40.d<?> dVarG = navOptions.g();
                kotlin.jvm.internal.s.f(dVarG);
                zS0 = s0(k9.r.j(s70.q.b(dVarG)), navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
            } else if (navOptions.getPopUpToRouteObject() != null) {
                Object popUpToRouteObject = navOptions.getPopUpToRouteObject();
                kotlin.jvm.internal.s.f(popUpToRouteObject);
                zS0 = t0(popUpToRouteObject, navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
            } else {
                if (navOptions.getPopUpToId() != -1) {
                    zS0 = s0(navOptions.getPopUpToId(), navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
                }
                z11 = false;
            }
            z11 = zS0;
        }
        final Bundle bundleD = node.d(args);
        if (navOptions != null && navOptions.getRestoreState() && this.backStackMap.containsKey(Integer.valueOf(node.n()))) {
            j0Var.f45117a = C0(node.n(), bundleD, navOptions, navigatorExtras);
            z12 = false;
        } else {
            z12 = navOptions != null && navOptions.getSingleTop() && Z(node, args);
            if (!z12) {
                i0(this._navigatorProvider.e(node.getNavigatorName()), kotlin.collections.u.e(C1815d0.Companion.b(C1815d0.INSTANCE, Q(), node, bundleD, P(), this.viewModel, null, null, 96, null)), navOptions, navigatorExtras, new z30.l() { // from class: j9.i
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return v.e0(j0Var, this, node, bundleD, (C1815d0) obj);
                    }
                });
            }
        }
        this.updateOnBackPressedCallbackEnabledCallback.invoke();
        Iterator<T> it2 = this.navigatorState.values().iterator();
        while (it2.hasNext()) {
            ((C1851m0.b) it2.next()).n(false);
        }
        if (z11 || j0Var.f45117a || z12) {
            u();
        } else {
            M0();
        }
    }

    public final <T> void g0(T route, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        kotlin.jvm.internal.s.i(route, "route");
        h0(J(route), navOptions, navigatorExtras);
    }

    public final void h0(String route, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        l30.s[] sVarArr;
        kotlin.jvm.internal.s.i(route, "route");
        if (this._graph == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + route + ". Navigation graph has not been set for NavController " + this + com.modiface.mfecommon.utils.h.f20778d).toString());
        }
        C1856n1 c1856n1T = T();
        C1840j1.b bVarU = c1856n1T.U(route, true, true, c1856n1T);
        if (bVarU == null) {
            throw new IllegalArgumentException("Navigation destination that matches route " + route + " cannot be found in the navigation graph " + this._graph);
        }
        C1840j1 destination = bVarU.getDestination();
        Bundle bundleD = destination.d(bVarU.getMatchingArgs());
        if (bundleD == null) {
            Map mapI = kotlin.collections.r0.i();
            if (mapI.isEmpty()) {
                sVarArr = new l30.s[0];
            } else {
                ArrayList arrayList = new ArrayList(mapI.size());
                for (Map.Entry entry : mapI.entrySet()) {
                    arrayList.add(l30.z.a((String) entry.getKey(), entry.getValue()));
                }
                sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
            }
            bundleD = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
            ba.i.a(bundleD);
        }
        C1840j1 destination2 = bVarU.getDestination();
        this.navController.l0(C1832h1.a.INSTANCE.a(C1805a2.a(C1840j1.INSTANCE.c(destination.r()))).a(), bundleD);
        f0(destination2, bundleD, navOptions, navigatorExtras);
    }

    public final void i0(AbstractC1837i2<? extends C1840j1> navigator, List<C1815d0> entries, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras, z30.l<? super C1815d0, j0> handler) {
        kotlin.jvm.internal.s.i(navigator, "navigator");
        kotlin.jvm.internal.s.i(entries, "entries");
        kotlin.jvm.internal.s.i(handler, "handler");
        this.addToBackStackHandler = handler;
        navigator.g(entries, navOptions, navigatorExtras);
        this.addToBackStackHandler = null;
    }

    public final void j0(Bundle startDestinationArgs) {
        Bundle bundle = this.navigatorStateToRestore;
        if (bundle != null) {
            Bundle bundleA = ba.b.a(bundle);
            if (ba.b.b(bundleA, "android-support-nav:controller:navigatorState:names")) {
                for (String str : ba.b.v(bundleA, "android-support-nav:controller:navigatorState:names")) {
                    AbstractC1837i2 abstractC1837i2E = this._navigatorProvider.e(str);
                    if (ba.b.b(bundleA, str)) {
                        abstractC1837i2E.l(ba.b.q(bundleA, str));
                    }
                }
            }
        }
        Bundle[] bundleArr = this.backStackToRestore;
        if (bundleArr != null) {
            for (Bundle bundle2 : bundleArr) {
                C1823f0 c1823f0 = new C1823f0(bundle2);
                C1840j1 c1840j1F = F(this, c1823f0.b(), null, 2, null);
                if (c1840j1F == null) {
                    throw new IllegalStateException("Restoring the Navigation back stack failed: destination " + C1840j1.INSTANCE.d(Q(), c1823f0.b()) + " cannot be found from the current destination " + N());
                }
                C1815d0 c1815d0D = c1823f0.d(Q(), c1840j1F, P(), this.viewModel);
                AbstractC1837i2<? extends C1840j1> abstractC1837i2E2 = this._navigatorProvider.e(c1840j1F.getNavigatorName());
                Map<AbstractC1837i2<? extends C1840j1>, C1851m0.b> map = this.navigatorState;
                C1851m0.b bVarL = map.get(abstractC1837i2E2);
                if (bVarL == null) {
                    bVarL = this.navController.l(abstractC1837i2E2);
                    map.put(abstractC1837i2E2, bVarL);
                }
                this.backQueue.add(c1815d0D);
                bVarL.q(c1815d0D);
                C1856n1 parent = c1815d0D.getDestination().getParent();
                if (parent != null) {
                    c0(c1815d0D, L(parent.n()));
                }
            }
            this.updateOnBackPressedCallbackEnabledCallback.invoke();
            this.backStackToRestore = null;
        }
        Collection<AbstractC1837i2<? extends C1840j1>> collectionValues = this._navigatorProvider.f().values();
        ArrayList<AbstractC1837i2<? extends C1840j1>> arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((AbstractC1837i2) obj).getIsAttached()) {
                arrayList.add(obj);
            }
        }
        for (AbstractC1837i2<? extends C1840j1> abstractC1837i2 : arrayList) {
            Map<AbstractC1837i2<? extends C1840j1>, C1851m0.b> map2 = this.navigatorState;
            C1851m0.b bVarL2 = map2.get(abstractC1837i2);
            if (bVarL2 == null) {
                bVarL2 = this.navController.l(abstractC1837i2);
                map2.put(abstractC1837i2, bVarL2);
            }
            abstractC1837i2.i(bVarL2);
        }
        if (this._graph == null || !this.backQueue.isEmpty()) {
            u();
        } else {
            if (this.navController.i()) {
                return;
            }
            C1856n1 c1856n1 = this._graph;
            kotlin.jvm.internal.s.f(c1856n1);
            f0(c1856n1, startDestinationArgs, null, null);
        }
    }

    public final void l0(C1851m0.b state, C1815d0 popUpTo, boolean saveState, final z30.a<j0> superCallback) {
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(popUpTo, "popUpTo");
        kotlin.jvm.internal.s.i(superCallback, "superCallback");
        AbstractC1837i2 abstractC1837i2E = this._navigatorProvider.e(popUpTo.getDestination().getNavigatorName());
        this.entrySavedState.put(popUpTo, Boolean.valueOf(saveState));
        if (!kotlin.jvm.internal.s.e(abstractC1837i2E, state.r())) {
            C1851m0.b bVar = this.navigatorState.get(abstractC1837i2E);
            kotlin.jvm.internal.s.f(bVar);
            bVar.i(popUpTo, saveState);
        } else {
            z30.l<? super C1815d0, j0> lVar = this.popFromBackStackHandler;
            if (lVar == null) {
                q0(popUpTo, new z30.a() { // from class: j9.u
                    @Override // z30.a
                    public final Object invoke() {
                        return v.k0(superCallback);
                    }
                });
            } else {
                lVar.invoke(popUpTo);
                superCallback.invoke();
            }
        }
    }

    public final boolean m0() {
        if (this.backQueue.isEmpty()) {
            return false;
        }
        C1840j1 c1840j1N = N();
        kotlin.jvm.internal.s.f(c1840j1N);
        return n0(c1840j1N.n(), true);
    }

    public final boolean n0(int destinationId, boolean inclusive) {
        return o0(destinationId, inclusive, false);
    }

    public final boolean o0(int destinationId, boolean inclusive, boolean saveState) {
        return s0(destinationId, inclusive, saveState) && u();
    }

    public final boolean p(String route) {
        kotlin.jvm.internal.s.i(route, "route");
        return s(route) && u();
    }

    public final boolean p0(String route, boolean inclusive, boolean saveState) {
        kotlin.jvm.internal.s.i(route, "route");
        return u0(route, inclusive, saveState) && u();
    }

    public final void q0(C1815d0 popUpTo, z30.a<j0> onComplete) {
        kotlin.jvm.internal.s.i(popUpTo, "popUpTo");
        kotlin.jvm.internal.s.i(onComplete, "onComplete");
        int iIndexOf = this.backQueue.indexOf(popUpTo);
        if (iIndexOf < 0) {
            b.INSTANCE.a("NavController", "Ignoring pop of " + popUpTo + " as it was not found on the current back stack");
            return;
        }
        int i11 = iIndexOf + 1;
        if (i11 != this.backQueue.size()) {
            s0(this.backQueue.get(i11).getDestination().n(), true, false);
        }
        x0(this, popUpTo, false, null, 6, null);
        onComplete.invoke();
        this.updateOnBackPressedCallbackEnabledCallback.invoke();
        u();
    }

    public final boolean r(int destinationId) {
        Iterator<T> it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            ((C1851m0.b) it.next()).n(true);
        }
        boolean zC0 = C0(destinationId, null, C1892x1.a(new z30.l() { // from class: j9.n
            @Override // z30.l
            public final Object invoke(Object obj) {
                return v.q((C1889w1) obj);
            }
        }), null);
        Iterator<T> it2 = this.navigatorState.values().iterator();
        while (it2.hasNext()) {
            ((C1851m0.b) it2.next()).n(false);
        }
        return zC0 && s0(destinationId, true, false);
    }

    public final void r0(AbstractC1837i2<? extends C1840j1> navigator, C1815d0 popUpTo, boolean saveState, z30.l<? super C1815d0, j0> handler) {
        kotlin.jvm.internal.s.i(navigator, "navigator");
        kotlin.jvm.internal.s.i(popUpTo, "popUpTo");
        kotlin.jvm.internal.s.i(handler, "handler");
        this.popFromBackStackHandler = handler;
        navigator.n(popUpTo, saveState);
        this.popFromBackStackHandler = null;
    }

    public final boolean s(String route) {
        kotlin.jvm.internal.s.i(route, "route");
        Iterator<T> it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            ((C1851m0.b) it.next()).n(true);
        }
        boolean zD0 = D0(route);
        Iterator<T> it2 = this.navigatorState.values().iterator();
        while (it2.hasNext()) {
            ((C1851m0.b) it2.next()).n(false);
        }
        return zD0 && u0(route, true, false);
    }

    public final boolean s0(int destinationId, boolean inclusive, boolean saveState) {
        C1840j1 destination;
        if (this.backQueue.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = kotlin.collections.u.R0(this.backQueue).iterator();
        while (true) {
            if (!it.hasNext()) {
                destination = null;
                break;
            }
            destination = ((C1815d0) it.next()).getDestination();
            AbstractC1837i2 abstractC1837i2E = this._navigatorProvider.e(destination.getNavigatorName());
            if (inclusive || destination.n() != destinationId) {
                arrayList.add(abstractC1837i2E);
            }
            if (destination.n() == destinationId) {
                break;
            }
        }
        if (destination != null) {
            return A(arrayList, destination, inclusive, saveState);
        }
        String strD = C1840j1.INSTANCE.d(Q(), destinationId);
        b.INSTANCE.a("NavController", "Ignoring popBackStack to destination " + strD + " as it was not found on the current back stack");
        return false;
    }

    public final C1815d0 t(C1840j1 destination, Bundle arguments) {
        kotlin.jvm.internal.s.i(destination, "destination");
        return C1815d0.Companion.b(C1815d0.INSTANCE, Q(), destination, arguments, P(), this.viewModel, null, null, 96, null);
    }

    public final <T> boolean t0(T route, boolean inclusive, boolean saveState) {
        kotlin.jvm.internal.s.i(route, "route");
        return u0(J(route), inclusive, saveState);
    }

    public final boolean u() {
        while (!this.backQueue.isEmpty() && (this.backQueue.last().getDestination() instanceof C1856n1)) {
            x0(this, this.backQueue.last(), false, null, 6, null);
        }
        C1815d0 c1815d0M = this.backQueue.m();
        if (c1815d0M != null) {
            this.backStackEntriesToDispatch.add(c1815d0M);
        }
        this.dispatchReentrantCount++;
        M0();
        int i11 = this.dispatchReentrantCount - 1;
        this.dispatchReentrantCount = i11;
        if (i11 == 0) {
            List<C1815d0> listN1 = kotlin.collections.u.n1(this.backStackEntriesToDispatch);
            this.backStackEntriesToDispatch.clear();
            for (C1815d0 c1815d0 : listN1) {
                Iterator it = kotlin.collections.u.k1(this.onDestinationChangedListeners).iterator();
                while (it.hasNext()) {
                    ((C1851m0.c) it.next()).a(this.navController, c1815d0.getDestination(), c1815d0.b());
                }
                this._currentBackStackEntryFlow.a(c1815d0);
            }
            this._currentBackStack.a(kotlin.collections.u.n1(this.backQueue));
            this._visibleEntries.a(y0());
        }
        return c1815d0M != null;
    }

    public final boolean u0(String route, boolean inclusive, boolean saveState) {
        C1815d0 c1815d0Previous;
        kotlin.jvm.internal.s.i(route, "route");
        if (this.backQueue.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        kotlin.collections.m<C1815d0> mVar = this.backQueue;
        ListIterator<C1815d0> listIterator = mVar.listIterator(mVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                c1815d0Previous = null;
                break;
            }
            c1815d0Previous = listIterator.previous();
            C1815d0 c1815d0 = c1815d0Previous;
            boolean zT = c1815d0.getDestination().t(route, c1815d0.b());
            if (inclusive || !zT) {
                arrayList.add(this._navigatorProvider.e(c1815d0.getDestination().getNavigatorName()));
            }
            if (zT) {
                break;
            }
        }
        C1815d0 c1815d02 = c1815d0Previous;
        C1840j1 destination = c1815d02 != null ? c1815d02.getDestination() : null;
        if (destination != null) {
            return A(arrayList, destination, inclusive, saveState);
        }
        b.INSTANCE.a("NavController", "Ignoring popBackStack to route " + route + " as it was not found on the current back stack");
        return false;
    }

    public final void w0(C1815d0 popUpTo, boolean saveState, kotlin.collections.m<C1823f0> savedState) {
        C1871r0 c1871r0;
        p0<Set<C1815d0>> p0VarD;
        Set<C1815d0> value;
        kotlin.jvm.internal.s.i(popUpTo, "popUpTo");
        kotlin.jvm.internal.s.i(savedState, "savedState");
        C1815d0 c1815d0Last = this.backQueue.last();
        if (!kotlin.jvm.internal.s.e(c1815d0Last, popUpTo)) {
            throw new IllegalStateException(("Attempted to pop " + popUpTo.getDestination() + ", which is not the top of the back stack (" + c1815d0Last.getDestination() + ')').toString());
        }
        kotlin.collections.u.N(this.backQueue);
        C1851m0.b bVar = this.navigatorState.get(get_navigatorProvider().e(c1815d0Last.getDestination().getNavigatorName()));
        boolean z11 = true;
        if ((bVar == null || (p0VarD = bVar.d()) == null || (value = p0VarD.getValue()) == null || !value.contains(c1815d0Last)) && !this.parentToChildCount.containsKey(c1815d0Last)) {
            z11 = false;
        }
        Lifecycle.State state = c1815d0Last.getLifecycle().getState();
        Lifecycle.State state2 = Lifecycle.State.CREATED;
        if (state.b(state2)) {
            if (saveState) {
                c1815d0Last.p(state2);
                savedState.addFirst(new C1823f0(c1815d0Last));
            }
            if (z11) {
                c1815d0Last.p(state2);
            } else {
                c1815d0Last.p(Lifecycle.State.DESTROYED);
                L0(c1815d0Last);
            }
        }
        if (saveState || z11 || (c1871r0 = this.viewModel) == null) {
            return;
        }
        c1871r0.t(c1815d0Last.getId());
    }

    public final List<C1815d0> y0() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            Set<C1815d0> value = ((C1851m0.b) it.next()).d().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : value) {
                C1815d0 c1815d0 = (C1815d0) obj;
                if (!arrayList.contains(c1815d0) && !c1815d0.h().b(Lifecycle.State.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            kotlin.collections.u.D(arrayList, arrayList2);
        }
        kotlin.collections.m<C1815d0> mVar = this.backQueue;
        ArrayList arrayList3 = new ArrayList();
        for (C1815d0 c1815d02 : mVar) {
            C1815d0 c1815d03 = c1815d02;
            if (!arrayList.contains(c1815d03) && c1815d03.h().b(Lifecycle.State.STARTED)) {
                arrayList3.add(c1815d02);
            }
        }
        kotlin.collections.u.D(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!(((C1815d0) obj2).getDestination() instanceof C1856n1)) {
                arrayList4.add(obj2);
            }
        }
        return arrayList4;
    }

    public final void z0(C1815d0 entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        if (!this.backQueue.contains(entry)) {
            throw new IllegalStateException("Cannot transition entry that is not in the back stack");
        }
        entry.p(Lifecycle.State.STARTED);
    }
}
