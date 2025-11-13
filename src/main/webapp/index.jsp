<!DOCTYPE html>
<html>
<head>
    <title>Kings School Portal</title>
    <style>
        body {
            font-family: Arial, sans-serif;
       background: linear-gradient(135deg, #232526 0%, #414345 100%);


            margin: 0;
            padding: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .container {
            background: #fff;
            padding: 40px;
            border-radius: 20px;
            box-shadow: 0px 8px 25px rgba(0, 0, 0, 0.2);
            text-align: center;
            width: 400px;
        }

        h1 {
            margin-bottom: 20px;
            color: #333;
        }

        p {
            font-size: 18px;
            margin-bottom: 15px;
        }

        .btn {
            display: block;
            width: 100%;
            padding: 12px;
            margin: 10px 0;
            background: #4CAF50;
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 18px;
            cursor: pointer;
            transition: 0.3s ease;
        }

        .btn:hover {
            background: #388E3C;
        }

        .btn.display {
            background: #2196F3;
        }

        .btn.display:hover {
            background: #1565C0;
        }
    </style>
</head>
<body>



    <div class="container">
        <h1>WELCOME TO KINGS SCHOOL</h1>

        <form action="register.jsp">
            <p>New Student? Register here</p>
            <input type="submit" value="Register" class="btn">
        </form>

        <form action="Display">
            <p>View all student records</p>
            <input type="submit" value="Display" class="btn display">
        </form>
    </div>
</body>
</html>