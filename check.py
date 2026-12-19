"""Compile the examples and check their console output using only standard tools."""
from pathlib import Path
from subprocess import run
from tempfile import TemporaryDirectory

# Main class, standard input, expected output
CASES = [('AVeryBigSum', '3 1000000000 1000000000 1000000000', '3000000000'),
 ('PrimeNumber', '1', 'Not Prime'),
 ('PrimeNumber', '17', 'Prime'),
 ('PrimeNumber', '49', 'Not Prime'),
 ('HarshadNumber', '0', 'Not Harshad Number'),
 ('HarshadNumber', '18', 'Harshad Number'),
 ('AutomorphicNumber', '25', 'Automorphic'),
 ('AutomorphicNumber', '7', 'Not automorphic'),
 ('Rectangle', '2 3', '***\n***'),
 ('Staircase', '3', '*\n**\n***')]

CASES += [
    ("BirthdayCakeCandles", "5 2 2 4 1 4", "2"),
    ("BirthdayCakeCandles", "3 7 7 7", "3"),
    ("BirthdayCakeCandles", "1 9", "1"),
    ("MaximumElementInAnArray", "3 -4 -1 -8", "-1"),
    ("MinimumElementInAnArray", "3 4 1 8", "1"),
    ("PrimeNumber", "2", "Prime"),
    ("AutomorphicNumber", "0", "Automorphic"),
]

with TemporaryDirectory() as out:
    sources = sorted(str(p) for p in Path(__file__).parent.rglob("*.java"))
    run(["javac", "-d", out, *sources], check=True, timeout=60)
    for main, data, expected in CASES:
        result = run(["java", "-cp", out, main], input=data, text=True,
                     capture_output=True, timeout=8, check=True)
        lines = [line.rstrip() for line in result.stdout.splitlines()]
        actual = "\n".join(lines)
        if actual != expected:
            raise AssertionError(f"{main} input {data!r}: expected {expected!r}, got {actual!r}")
    print(f"Compiled {len(sources)} files. Passed {len(CASES)} console checks.")
