class Node {
    Patient patient;
    Node left;
    Node right;

    public Node(Patient patient) {
        this.patient = patient;
        this.left = null;
        this.right = null;
    }
}

public class PatientBST {
    static Node root = null, ptr, pre, ptr1, pre1;

    public void create(Patient p) {
        Node newnode = new Node(p);
        if (root == null) {
            root = newnode;
        } else {
            ptr = root;
            while (ptr != null) {
                pre = ptr;
                if (p.patientId < ptr.patient.patientId) {
                    ptr = ptr.left;
                } else {
                    ptr = ptr.right;
                }
            }
            if (p.patientId < pre.patient.patientId) {
                pre.left = newnode;
            } else {
                pre.right = newnode;
            }
        }
    }

    public void buildTree(java.util.List<Patient> patients) {
        for (Patient p : patients) {
            create(p);
        }
    }

    public Patient search(int x) {
        ptr = root;
        while (ptr != null) {
            if (x == ptr.patient.patientId) {
                return ptr.patient;
            }
            if (x < ptr.patient.patientId) {
                ptr = ptr.left;
            } else {
                ptr = ptr.right;
            }
        }
        return null;
    }

    public boolean delete(int x) {
        ptr = root;
        pre = null;
        while (ptr != null && ptr.patient.patientId != x) {
            pre = ptr;
            if (x < ptr.patient.patientId) {
                ptr = ptr.left;
            } else {
                ptr = ptr.right;
            }
        }

        if (ptr == null) {
            return false;
        }

        if (ptr.left == null && ptr.right == null) {
            if (ptr == root) {
                root = null;
            } else if (pre.left == ptr) {
                pre.left = null;
            } else {
                pre.right = null;
            }
        } else if (ptr.left != null && ptr.right != null) {
            pre1 = ptr;
            ptr1 = ptr.left;
            while (ptr1.right != null) {
                pre1 = ptr1;
                ptr1 = ptr1.right;
            }
            ptr.patient = ptr1.patient;
            if (pre1 == ptr) {
                pre1.left = ptr1.left;
            } else {
                pre1.right = ptr1.left;
            }
        } else {
            if (ptr == root) {
                if (ptr.left != null) {
                    root = ptr.left;
                } else {
                    root = ptr.right;
                }
            } else if (pre.left == ptr) {
                if (ptr.left != null) {
                    pre.left = ptr.left;
                } else {
                    pre.left = ptr.right;
                }
            } else {
                if (ptr.left != null) {
                    pre.right = ptr.left;
                } else {
                    pre.right = ptr.right;
                }
            }
        }
        return true;
    }

    public Patient getMinId() {
        if (root == null) return null;
        Node current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.patient;
    }

    public Patient getMaxId() {
        if (root == null) return null;
        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.patient;
    }

    public void inorder() {
        if (root == null) {
            System.out.println("BST is empty.");
            return;
        }
        System.out.println("--- Patients by Ascending ID ---");
        inorderRec(root);
    }

    private void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.println(root.patient.toString());
            inorderRec(root.right);
        }
    }
}
