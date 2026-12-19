from calculator import add


def test_add_positive_numbers():
    assert add(3, 4) == 7


def test_add_negative_numbers():
    assert add(-3, 2) == -1


def test_add_zero():
    assert add(5, 0) == 5


def test_add_decimals():
    assert add(2.2, 3.3) == 5.5
