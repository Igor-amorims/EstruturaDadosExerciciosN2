package ListaaFilasPilhasDeques;

public class Exerc26Queue {

		    public static void main(String[] args) {
		        Exerc26 s0 = new Exerc26(7);
		        Queue q0 = new Queue(7);
		        s0.push(2);
		        s0.push(3);
		        q0.enqueue(1);
		        q0.enqueue(2);
		        q0.enqueue(4);

		        System.out.println("=== Estado Inicial ===");
		        s0.printState();
		        q0.printState();
		        System.out.println();

		        // a) s.push(q.dequeue());
		        System.out.println("a) s.push(q.dequeue());");
		        Exerc26 sa = s0.copy();
		        Queue qa = q0.copy();
		        sa.push(qa.dequeue());
		        sa.printState();
		        qa.printState();
		        System.out.println();

		        // b) s.push(q.getFirst());
		        System.out.println("b) s.push(q.getFirst());");
		        Exerc26 sb = s0.copy();
		        Queue qb = q0.copy();
		        sb.push(qb.getFirst());
		        sb.printState();
		        qb.printState();
		        System.out.println();

		        // c) q.enqueue(q.dequeue());
		        System.out.println("c) q.enqueue(q.dequeue());");
		        Exerc26 sc = s0.copy();
		        Queue qc = q0.copy();
		        qc.enqueue(qc.dequeue());
		        sc.printState();
		        qc.printState();
		        System.out.println();

		        // d) s.push(s.pop());
		        System.out.println("d) s.push(s.pop());");
		        Exerc26 sd = s0.copy();
		        Queue qd = q0.copy();
		        sd.push(sd.pop());
		        sd.printState();
		        qd.printState();
		        System.out.println();

		        // e) q.enqueue(s.pop());
		        System.out.println("e) q.enqueue(s.pop());");
		        Exerc26 se = s0.copy();
		        Queue qe = q0.copy();
		        qe.enqueue(se.pop());
		        se.printState();
		        qe.printState();
	    }
	}
